/*     */ package WEB.com.insigma.siis.local.business.civilrelief.childrentoreview;
/*     */ 
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hxk1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hxk2;
/*     */ import com.insigma.siis.local.business.civilrelief.childrendifficulties.ChildrendifficultiesBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilrelief.childrendifficulties.ChildrendifficultieDTO;
/*     */ import com.insigma.siis.local.module.civilrelief.childrentoreview.ChildrentoreviewDTO;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChildrentoreviewBS
/*     */   extends BSSupport
/*     */ {
/*     */   public ChildrentoreviewDTO checkPerson(String aac001) throws Exception {
/*  49 */     ChildrentoreviewDTO dto = new ChildrentoreviewDTO();
/*  50 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     List<Hkc1> hkc1lst = sess.createQuery("from Hkc1 b where b.aac001 = " + aac001 + " and b.aae100 = '1'and exists (from Hkc2 c where b.hkc001 = c.id.hkc001 and c.hkc305 = '1')").list();
/*  56 */     List<Ac01> ac01lst = sess.createQuery("from Ac01 where aac001 = " + aac001).list();
/*  57 */     if (hkc1lst.size() == 0 || ac01lst.size() == 0) {
/*  58 */       throw new Exception("鏌ヨ涓嶅埌璇ヤ汉鍛樼浉鍏充俊鎭?);
/*     */     }
/*  60 */     if (hkc1lst.size() != 0) {
/*  61 */       Hkc1 hkc1 = hkc1lst.get(0);
/*  62 */       BeanUtil.propertyCopy(hkc1, dto);
/*     */     } 
/*  64 */     if (ac01lst.size() != 0) {
/*  65 */       Ac01 ac01 = ac01lst.get(0);
/*  66 */       dto.setAae135(ac01.getAae135());
/*     */     } 
/*  68 */     String sql1 = "select hkc001,hxk002 from hxk1 where aac001=" + aac001 + " and aae100 = '0' ";
/*  69 */     CommonQueryBS query1 = new CommonQueryBS();
/*  70 */     query1.setConnection(sess.connection());
/*  71 */     query1.setQuerySQL(sql1);
/*  72 */     Vector<?> vector1 = query1.query();
/*  73 */     Iterator<?> iterator1 = vector1.iterator();
/*  74 */     while (iterator1.hasNext()) {
/*  75 */       HashMap tmp1 = (HashMap)iterator1.next();
/*  76 */       String hkc001 = tmp1.get("hkc001").toString();
/*  77 */       String hxk002 = tmp1.get("hxk002").toString();
/*  78 */       ChildrendifficultiesBS bs = new ChildrendifficultiesBS();
/*  79 */       ChildrendifficultieDTO dto1 = bs.getSalvage(hxk002, hkc001, aac001);
/*  80 */       dto.setHkc038(dto1.getHkc038());
/*  81 */       dto.setHxk002(hxk002);
/*     */     } 
/*  83 */     return dto;
/*     */   }
/*     */   
/*     */   public void save(ChildrentoreviewDTO dto) throws Exception {
/*  87 */     String aab341 = dto.getAab341();
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     if (aab341 != null && !aab341.equals("")) {
/*  90 */       if (aab341.equals("1")) {
/*  91 */         List<Hxk1> Hxk1lst = sess.createQuery("from Hxk1 where hkc001 = " + dto.getHkc001() + " and aae100='0'").list();
/*  92 */         List<Hxk2> Hxk2lst = sess.createQuery("from Hxk2 where hkc001 = " + dto.getHkc001() + " and aae100='0'").list();
/*     */         
/*  94 */         if (Hxk1lst.size() == 0 || Hxk1lst.size() == 0) {
/*  95 */           throw new Exception("鏌ヨ涓嶅埌璇ヤ汉鍛樼浉鍏充俊鎭?);
/*     */         }
/*  97 */         if (Hxk1lst.size() != 0 && Hxk1lst.size() != 0) {
/*  98 */           Hxk1 hxk1 = Hxk1lst.get(0);
/*  99 */           hxk1.setAae100("1");
/* 100 */           sess.save(hxk1);
/* 101 */           Hxk2 hxk2 = Hxk2lst.get(0);
/* 102 */           hxk2.setAae100("1");
/* 103 */           sess.save(hxk2);
/*     */           
/* 105 */           Ac60 ac60 = new Ac60();
/* 106 */           Ac60Id id = new Ac60Id();
/* 107 */           id.setAac001(hxk1.getAac001());
/* 108 */           id.setEae003("94");
/* 109 */           ac60.setId(id);
/* 110 */           ac60.setAaz001(Long.valueOf(0L));
/* 111 */           ac60.setAaz159(Long.valueOf(0L));
/* 112 */           ac60.setEae007(Long.valueOf(Long.parseLong(hxk1.getAae030().toString().substring(0, 6))));
/* 113 */           ac60.setEae008(Long.valueOf(Long.parseLong(hxk1.getAae031().toString().substring(0, 6))));
/* 114 */           ac60.setAae116("0");
/* 115 */           ac60.setAae145("11");
/* 116 */           ac60.setAae008(hxk1.getAae008());
/* 117 */           ac60.setAae010(hxk1.getAae010());
/* 118 */           sess.save(ac60);
/*     */           
/* 120 */           Ac61 ac61 = new Ac61();
/* 121 */           ac61.setAac001(hxk1.getAac001());
/* 122 */           ac61.setAaa036("800020");
/* 123 */           ac61.setAae019(Double.valueOf(Double.parseDouble(hxk1.getHkc038())));
/* 124 */           ac61.setAae041(Long.valueOf(Long.parseLong(hxk1.getAae030().toString().substring(0, 6))));
/* 125 */           ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 126 */           sess.save(ac61);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 130 */       throw new Exception("璇烽€夋嫨瀹℃牳缁撴灉锛?);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilrelief\childrentoreview\ChildrentoreviewBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
