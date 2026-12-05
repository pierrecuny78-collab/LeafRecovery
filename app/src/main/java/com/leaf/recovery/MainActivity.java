package com.leaf.recovery;

import android.app.*;
import android.os.*;
import android.content.*;
import android.net.Uri;
import android.database.Cursor;
import android.provider.OpenableColumns;
import android.view.*;
import android.widget.*;
import android.graphics.BitmapFactory;
import androidx.core.content.FileProvider;
import java.io.*;
import java.util.*;
import android.util.Base64;

public class MainActivity extends Activity {
  LinearLayout root, list;
  EditText search;
  ArrayList<Item> data=new ArrayList<>();
  ArrayList<String> categories=new ArrayList<>();
  String active="Toutes";
  File store;
  static class Item { String path,name,mime,source,category,description,url; Item(String p,String n,String m,String s,String c,String d,String u){path=p;name=n;mime=m;source=s;category=c;description=d;url=u;} }
  public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(0xff173b2b);getWindow().setNavigationBarColor(0xff10291f);store=new File(getFilesDir(),"library");store.mkdirs();load();build();receive(getIntent());}
  public void onNewIntent(Intent i){super.onNewIntent(i);setIntent(i);receive(i);}
  void build(){
    root=new LinearLayout(this);root.setOrientation(1);root.setPadding(16,16,16,8);root.setBackgroundColor(0xfff5faf6);
    TextView title=new TextView(this);title.setText("LeafRecovery");title.setTextSize(27);title.setTextColor(0xff17633e);title.setTypeface(null,1);root.addView(title);
    TextView sub=new TextView(this);sub.setText("Ta bibliothèque multimédia centrale");sub.setTextColor(0xff52665a);root.addView(sub);
    search=new EditText(this);search.setSingleLine(true);search.setHint("Rechercher dans ma bibliothèque…");root.addView(search);
    LinearLayout discovery=new LinearLayout(this);
    Button external=btn("Recherche réseaux sociaux");external.setOnClickListener(v->externalSearch());discovery.addView(external,new LinearLayout.LayoutParams(0,-2,1));
    Button colors=btn("LeafColour");colors.setOnClickListener(v->showLeafColour());discovery.addView(colors,new LinearLayout.LayoutParams(0,-2,1));root.addView(discovery);
    LinearLayout actions=new LinearLayout(this);Button add=btn("Importer");add.setOnClickListener(v->pick());actions.addView(add,new LinearLayout.LayoutParams(0,-2,1));Button cat=btn("Gérer catégories");cat.setOnClickListener(v->manageCategories());actions.addView(cat,new LinearLayout.LayoutParams(0,-2,1));root.addView(actions);
    HorizontalScrollView hs=new HorizontalScrollView(this);LinearLayout chips=new LinearLayout(this);for(String c:categories){Button b=btn(c);b.setOnClickListener(v->{active=c;render();});chips.addView(b);}Button all=btn("Toutes");all.setOnClickListener(v->{active="Toutes";render();});chips.addView(all);hs.addView(chips);root.addView(hs);
    TextView h=new TextView(this);h.setText("Contenus reçus");h.setTextSize(20);h.setPadding(0,12,0,6);root.addView(h);
    ScrollView sc=new ScrollView(this);list=new LinearLayout(this);list.setOrientation(1);sc.addView(list);root.addView(sc,new LinearLayout.LayoutParams(-1,0,1));
    LinearLayout nav=new LinearLayout(this);nav.setGravity(Gravity.CENTER);String[] names={"Accueil","Pinterest","YouTube","Instagram"};for(String n:names){Button b=btn(n);b.setOnClickListener(v->{if(n.equals("Accueil")){active="Toutes";render();}else Toast.makeText(this,"Envoi depuis la bibliothèque : sélectionne un contenu puis "+n,Toast.LENGTH_SHORT).show();});nav.addView(b,new LinearLayout.LayoutParams(0,-2,1));}root.addView(nav);
    search.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){render();}public void afterTextChanged(android.text.Editable e){}});
    setContentView(root);render();
  }
  Button btn(String s){Button b=new Button(this);b.setText(s);return b;}
  void externalSearch(){EditText q=new EditText(this);q.setSingleLine(true);q.setHint("Que veux-tu trouver ?");
    String[] providers={"Pinterest","YouTube","Instagram","Reddit","TikTok","Facebook","X","Threads","Twitch","Vimeo","Dailymotion","Tumblr","Snapchat","Recherche Web"};
    new AlertDialog.Builder(this).setTitle("Choisir un réseau ou un moteur").setView(q).setItems(providers,(d,w)->{
      String term=q.getText().toString().trim();if(term.isEmpty()){Toast.makeText(this,"Saisis une recherche.",Toast.LENGTH_SHORT).show();return;}
      try{String e=java.net.URLEncoder.encode(term,"UTF-8");String u;
        switch(w){
          case 0:u="https://www.pinterest.com/search/pins/?q="+e;break;
          case 1:u="https://www.youtube.com/results?search_query="+e;break;
          case 2:u="https://www.instagram.com/explore/search/keywords/?q="+e;break;
          case 3:u="https://www.reddit.com/search/?q="+e;break;
          case 4:u="https://www.tiktok.com/search?q="+e;break;
          case 5:u="https://www.facebook.com/search/top/?q="+e;break;
          case 6:u="https://x.com/search?q="+e;break;
          case 7:u="https://www.threads.net/search?q="+e;break;
          case 8:u="https://www.twitch.tv/search?term="+e;break;
          case 9:u="https://vimeo.com/search?q="+e;break;
          case 10:u="https://www.dailymotion.com/search/"+e;break;
          case 11:u="https://www.tumblr.com/search/"+e;break;
          case 12:u="https://www.snapchat.com/";break;
          default:u="https://www.google.com/search?q="+e;
        }
        startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(u)));
      }catch(Exception ex){Toast.makeText(this,"Recherche impossible.",Toast.LENGTH_LONG).show();}
    }).setNegativeButton("Annuler",null).show();
  }
  void showLeafColour(){String[] n={"Leaf Navy #0F1B2B","Leaf Green #22C55E","Pinterest #C52D43","YouTube #E62117","Instagram #C13584","Leaf Science #16A34A","Leaf Technologie #8B5CF6","Leaf Math #F59E0B","Leaf Physique-Chimie #FACC15","Leaf Français #9F1239","Leaf English #2563EB","Leaf Langues #0F766E","Leaf Biologie #84CC16","Leaf Arts #DB2777","Leaf Musique #0891B2","Leaf Code #4F46E5","Printemps #74B86A","Été #F4B942","Automne #C56A32","Hiver #8BB9E8"};int[] c={0xff0f1b2b,0xff22c55e,0xffc52d43,0xffe62117,0xffc13584,0xff16a34a,0xff8b5cf6,0xfff59e0b,0xfffacc15,0xff9f1239,0xff2563eb,0xff0f766e,0xff84cc16,0xffdb2777,0xff0891b2,0xff4f46e5,0xff74b86a,0xfff4b942,0xffc56a32,0xff8bb9e8};LinearLayout p=new LinearLayout(this);p.setOrientation(1);p.setPadding(20,12,20,12);for(int i=0;i<n.length;i++){TextView v=new TextView(this);v.setText("   "+n[i]);v.setTextColor(i==0?0xffffffff:0xff142033);v.setTextSize(15);v.setPadding(12,12,12,12);v.setBackgroundColor(c[i]);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.bottomMargin=5;p.addView(v,lp);}new AlertDialog.Builder(this).setTitle("LeafColour — palette").setView(p).setPositiveButton("Fermer",null).show();
  }
  void pick(){Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("*/*");i.putExtra(Intent.EXTRA_MIME_TYPES,new String[]{"image/*","video/*"});i.addCategory(Intent.CATEGORY_OPENABLE);i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION|Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION);startActivityForResult(i,9);}
  protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(r==9&&c==-1&&d!=null&&d.getData()!=null)copy(d.getData(),"Import local");}
  void receive(Intent i){if(i==null)return;String a=i.getAction();if(Intent.ACTION_SEND.equals(a)){Uri u=i.getParcelableExtra(Intent.EXTRA_STREAM);if(u!=null)copy(u,"Partagé depuis Android");else{CharSequence t=i.getCharSequenceExtra(Intent.EXTRA_TEXT);if(t!=null)addLink(t.toString());}}else if(Intent.ACTION_SEND_MULTIPLE.equals(a)){ArrayList<Uri> us=i.getParcelableArrayListExtra(Intent.EXTRA_STREAM);if(us!=null)for(Uri u:us)copy(u,"Partagé depuis Android");}}
  void copy(Uri u,String src){try{String mime=getContentResolver().getType(u);if(mime==null)mime="application/octet-stream";String name=u.getLastPathSegment();try(Cursor c=getContentResolver().query(u,null,null,null,null)){if(c!=null&&c.moveToFirst()){int x=c.getColumnIndex(OpenableColumns.DISPLAY_NAME);if(x>=0)name=c.getString(x);}}if(name==null)name="media";File f=new File(store,System.currentTimeMillis()+"_"+name.replaceAll("[^a-zA-Z0-9._-]","_"));try(InputStream in=getContentResolver().openInputStream(u);OutputStream out=new FileOutputStream(f)){byte[] b=new byte[8192];int n;while((n=in.read(b))>0)out.write(b,0,n);}data.add(new Item(f.getAbsolutePath(),name,mime,src,categories.isEmpty()?"À classer":categories.get(0),"",""));save();render();Toast.makeText(this,"Média reçu et copié dans LeafRecovery",Toast.LENGTH_SHORT).show();}catch(Exception e){Toast.makeText(this,"Réception impossible : "+e.getMessage(),Toast.LENGTH_LONG).show();}}
  void addLink(String s){data.add(new Item("LINK:"+Base64.encodeToString(s.getBytes(),Base64.NO_WRAP),s,"text/plain","Lien partagé","À classer","",""));save();render();}
  void manageCategories(){EditText input=new EditText(this);input.setHint("Nom de la nouvelle catégorie");new AlertDialog.Builder(this).setTitle("Ajouter une catégorie").setView(input).setPositiveButton("Créer",(d,w)->{String n=input.getText().toString().trim();if(!n.isEmpty()&&!categories.contains(n)){categories.add(n);save();build();}}).setNeutralButton("Renommer / supprimer",(d,w)->categoryActions()).setNegativeButton("Annuler",null).show();}
  void categoryActions(){if(categories.isEmpty()){Toast.makeText(this,"Aucune catégorie",0).show();return;}String[] a=categories.toArray(new String[0]);new AlertDialog.Builder(this).setTitle("Choisir une catégorie").setItems(a,(d,w)->{String old=a[w];EditText e=new EditText(this);e.setText(old);new AlertDialog.Builder(this).setTitle(old).setView(e).setPositiveButton("Renommer",(x,y)->{String n=e.getText().toString().trim();if(!n.isEmpty()){for(Item it:data)if(it.category.equals(old))it.category=n;categories.set(w,n);save();build();}}).setNegativeButton("Supprimer",(x,y)->{categories.remove(old);for(Item it:data)if(it.category.equals(old))it.category="À classer";save();build();}).show();}).show();}
  void render(){if(list==null)return;list.removeAllViews();String q=search.getText().toString().toLowerCase();for(Item it:data){if(!active.equals("Toutes")&&!it.category.equals(active))continue;if(!(it.name.toLowerCase().contains(q)||it.description.toLowerCase().contains(q)||it.url.toLowerCase().contains(q)))continue;LinearLayout card=new LinearLayout(this);card.setOrientation(1);card.setPadding(8,10,8,10);TextView t=new TextView(this);t.setText((it.mime.startsWith("video/")?"▶ ":"▧ ")+it.name);t.setTextSize(17);t.setTextColor(0xff203b2c);card.addView(t);TextView info=new TextView(this);info.setText(it.source+" • "+it.category+" • "+it.mime);card.addView(info);
    if(it.path.startsWith("LINK:")){String link=new String(Base64.decode(it.path.substring(5),Base64.DEFAULT));Button open=btn("Ouvrir le lien");open.setOnClickListener(v->{try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(link)));}catch(Exception ignored){}});card.addView(open);}
    else if(it.mime.startsWith("image/")){ImageView im=new ImageView(this);im.setAdjustViewBounds(true);im.setMaxHeight(300);im.setImageBitmap(BitmapFactory.decodeFile(it.path));card.addView(im);im.setOnClickListener(v->new AlertDialog.Builder(this).setTitle(it.name).setView(new ImageView(this){{setImageBitmap(BitmapFactory.decodeFile(it.path));setAdjustViewBounds(true);}}).setPositiveButton("Fermer",null).show());}
    else if(it.mime.startsWith("video/")){Button play=btn("▶ Lire ici");play.setOnClickListener(v->{VideoView vv=new VideoView(this);vv.setVideoPath(it.path);new AlertDialog.Builder(this).setTitle(it.name).setView(vv).setPositiveButton("Fermer",(d,w)->vv.stopPlayback()).show();vv.start();});card.addView(play);}
    LinearLayout row=new LinearLayout(this);Button move=btn("Catégorie");move.setOnClickListener(v->moveItem(it));row.addView(move,new LinearLayout.LayoutParams(0,-2,1));Button send=btn("Envoyer vers Leaf");send.setOnClickListener(v->sendToLeaf(it));row.addView(send,new LinearLayout.LayoutParams(0,-2,1));Button del=btn("Supprimer");del.setOnClickListener(v->new AlertDialog.Builder(this).setMessage("Supprimer ce contenu ?").setPositiveButton("Supprimer",(d,w)->{data.remove(it);if(!it.path.startsWith("LINK:"))new File(it.path).delete();save();render();}).setNegativeButton("Annuler",null).show());row.addView(del,new LinearLayout.LayoutParams(0,-2,1));card.addView(row);list.addView(card);View line=new View(this);line.setBackgroundColor(0xffdce9df);list.addView(line,new LinearLayout.LayoutParams(-1,1));}}
  void moveItem(Item it){if(categories.isEmpty()){manageCategories();return;}String[] a=categories.toArray(new String[0]);new AlertDialog.Builder(this).setTitle("Déplacer vers").setItems(a,(d,w)->{it.category=a[w];save();render();}).show();}
  void sendToLeaf(Item it){String pkg=it.source.toLowerCase().contains("pinterest")?"com.leaf.pinterestrecovery":it.source.toLowerCase().contains("youtube")?"com.leaf.youtuberecovery":it.source.toLowerCase().contains("instagram")?"com.leaf.instagramrecovery":null;if(pkg==null){new AlertDialog.Builder(this).setTitle("Destination").setItems(new String[]{"LeafPinterestRecovery","LeafYoutubeRecovery","LeafInstagramRecovery"},(d,w)->sendPackage(it,new String[]{"com.leaf.pinterestrecovery","com.leaf.youtuberecovery","com.leaf.instagramrecovery"}[w])).show();}else sendPackage(it,pkg);}
  void sendPackage(Item it,String pkg){try{Intent s=new Intent(Intent.ACTION_SEND);s.setPackage(pkg);s.setType(it.mime);if(it.path.startsWith("LINK:"))s.putExtra(Intent.EXTRA_TEXT,new String(Base64.decode(it.path.substring(5),Base64.DEFAULT)));else{Uri u=FileProvider.getUriForFile(this,"com.leaf.recovery.files",new File(it.path));s.putExtra(Intent.EXTRA_STREAM,u);s.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);}startActivity(s);}catch(Exception e){Toast.makeText(this,"Application destinataire absente ou transfert impossible. Utilise Partager pour choisir une application.",Toast.LENGTH_LONG).show();}}
  void save(){StringBuilder b=new StringBuilder();for(String c:categories)b.append("C|").append(enc(c)).append("\n");for(Item i:data)b.append("I|").append(enc(i.path)).append("|").append(enc(i.name)).append("|").append(enc(i.mime)).append("|").append(enc(i.source)).append("|").append(enc(i.category)).append("|").append(enc(i.description)).append("|").append(enc(i.url)).append("\n");getPreferences(0).edit().putString("db",b.toString()).apply();}
  String enc(String s){return Base64.encodeToString(s.getBytes(),Base64.NO_WRAP);}String dec(String s){return new String(Base64.decode(s,Base64.DEFAULT));}
  void load(){String raw=getPreferences(0).getString("db","");for(String l:raw.split("\n")){String[] p=l.split("\\|",-1);try{if(p[0].equals("C"))categories.add(dec(p[1]));else if(p[0].equals("I")&&p.length==8)data.add(new Item(dec(p[1]),dec(p[2]),dec(p[3]),dec(p[4]),dec(p[5]),dec(p[6]),dec(p[7])));}catch(Exception ignored){}}if(categories.isEmpty())categories.addAll(Arrays.asList("À classer","Images","Vidéos","Inspirations"));}
}