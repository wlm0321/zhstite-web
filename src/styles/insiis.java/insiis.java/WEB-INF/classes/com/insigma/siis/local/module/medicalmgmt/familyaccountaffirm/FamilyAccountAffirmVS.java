/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.familyaccountaffirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.familyaccountaffirm.bs.FamilyAccountAffirmBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.familyaccountaffirm.entity.Kd01;
/*     */ import com.insigma.siis.local.module.medicalmgmt.familyaccountaffirm.FamilyAccountAffirmDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ public class FamilyAccountAffirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public FamilyAccountAffirmDTO queryBoundInfo(Long aac001, String aae100) throws AppException {
/*  20 */     FamilyAccountAffirmBS bs = new FamilyAccountAffirmBS();
/*  21 */     return bs.queryBoundInfo(aac001, aae100);
/*     */   }
/*     */   
/*     */   public FamilyAccountAffirmDTO queryBoundInfo2(Long aac001, String aae100, String aae016) throws AppException {
/*  25 */     FamilyAccountAffirmBS bs = new FamilyAccountAffirmBS();
/*  26 */     return bs.queryBoundInfo2(aac001, aae100, aae016);
/*     */   }
/*     */   
/*     */   public FamilyAccountAffirmDTO queryBoundInfo2verify(Long aac001) throws AppException {
/*  30 */     FamilyAccountAffirmBS bs = new FamilyAccountAffirmBS();
/*  31 */     return bs.queryBoundInfo2verify(aac001);
/*     */   }
/*     */   
/*     */   public FamilyAccountAffirmDTO queryBoundInfo1(Long aac002, String aae100) throws AppException {
/*  35 */     FamilyAccountAffirmBS bs = new FamilyAccountAffirmBS();
/*  36 */     return bs.queryBoundInfo1(aac002, aae100);
/*     */   }
/*     */   
/*     */   public Ac01 checkBeBoundPeople(Long aac001) throws AppException {
/*  40 */     FamilyAccountAffirmBS bs = new FamilyAccountAffirmBS();
/*  41 */     return bs.checkBeBoundPeople(aac001);
/*     */   }
/*     */   
/*     */   public Ac01 checkBoundPeople(Long aac001, Long aac002) throws AppException {
/*  45 */     FamilyAccountAffirmBS bs = new FamilyAccountAffirmBS();
/*  46 */     return bs.checkBoundPeople(aac001, aac002);
/*     */   }
/*     */   
/*     */   public void save(FamilyAccountAffirmDTO dto) throws AppException {
/*  50 */     if (dto.getFlag().equals("1")) {
/*  51 */       (new FamilyAccountAffirmBS()).saveAffirm(dto);
/*  52 */     } else if (dto.getFlag().equals("2")) {
/*  53 */       (new FamilyAccountAffirmBS()).cancelAffirm(dto);
/*     */     } else {
/*  55 */       (new FamilyAccountAffirmBS()).updateAffirm(dto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void doaudit(FamilyAccountAffirmDTO dto) throws Exception {
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     JSONArray jList = JSONArray.fromObject(dto.getGridData());
/*  62 */     if (dto.getAuditFlag().equals("1")) {
/*  63 */       for (int i = 0; i < jList.size(); i++) {
/*  64 */         JSONObject jo = jList.getJSONObject(i);
/*  65 */         if (jo.get("check") != null && !jo.get("check").equals("") && jo.getBoolean("check")) {
/*  66 */           Kd01 kd01 = new Kd01();
/*  67 */           kd01 = (Kd01)sess.load(Kd01.class, 
/*  68 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz220")));
/*     */           
/*  70 */           String eae024 = "0";
/*  71 */           String eae025 = "I";
/*     */           
/*  73 */           if (kd01.getAae016().equals("5")) {
/*  74 */             eae024 = "2";
/*  75 */             eae025 = "D";
/*  76 */             kd01.setAae016("1");
/*  77 */             kd01.setAae100("0");
/*  78 */             kd01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  79 */             kd01.setAae015(HBUtil.getSysdate());
/*  80 */             sess.update(kd01);
/*  81 */           } else if (kd01.getAae016().equals("4")) {
/*  82 */             eae024 = "1";
/*  83 */             eae025 = "U";
/*  84 */             kd01.setAae016("1");
/*  85 */             kd01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  86 */             kd01.setAae015(HBUtil.getSysdate());
/*  87 */             kd01.setAae100("1");
/*  88 */             sess.update(kd01);
/*  89 */             Kd01 kd01_1 = (Kd01)sess.createQuery("from Kd01 where aae016 = '6' and aac002= " + kd01.getAac002()).uniqueResult();
/*  90 */             if (kd01_1 != null) {
/*  91 */               kd01_1.setAae016("1");
/*  92 */               kd01_1.setAae100("0");
/*  93 */               kd01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  94 */               kd01.setAae015(HBUtil.getSysdate());
/*  95 */               sess.update(kd01_1);
/*     */             } 
/*     */           } else {
/*  98 */             kd01.setAae016("1");
/*  99 */             kd01.setAae100("1");
/* 100 */             kd01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 101 */             kd01.setAae015(HBUtil.getSysdate());
/* 102 */             sess.update(kd01);
/*     */           } 
/*     */         } 
/*     */       } 
/* 106 */     } else if (dto.getAuditFlag().equals("2")) {
/* 107 */       for (int i = 0; i < jList.size(); i++) {
/* 108 */         JSONObject jo = jList.getJSONObject(i);
/* 109 */         if (!jo.get("check").equals("") && jo.getBoolean("check")) {
/* 110 */           Kd01 kd01 = new Kd01();
/* 111 */           String eae024 = "0";
/* 112 */           String eae025 = "I";
/* 113 */           kd01 = (Kd01)sess.load(Kd01.class, 
/* 114 */               Long.valueOf(jList.getJSONObject(i).getLong("aaz220")));
/* 115 */           if (kd01.getAae016().equals("5")) {
/* 116 */             eae024 = "2";
/* 117 */             eae025 = "D";
/* 118 */             kd01.setAae016("2");
/* 119 */             kd01.setAae100("1");
/* 120 */             kd01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 121 */             kd01.setAae015(HBUtil.getSysdate());
/* 122 */             sess.update(kd01);
/* 123 */           } else if (kd01.getAae016().equals("4")) {
/* 124 */             eae024 = "1";
/* 125 */             eae025 = "U";
/* 126 */             kd01.setAae016("2");
/* 127 */             kd01.setAae100("0");
/* 128 */             kd01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 129 */             kd01.setAae015(HBUtil.getSysdate());
/* 130 */             sess.update(kd01);
/* 131 */             Kd01 kd01_1 = (Kd01)sess.createQuery("from Kd01 where aae016 = '6' and aac002= " + kd01.getAac002()).uniqueResult();
/* 132 */             if (kd01_1 != null) {
/* 133 */               kd01_1.setAae016("2");
/* 134 */               kd01_1.setAae100("1");
/* 135 */               kd01_1.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 136 */               kd01_1.setAae015(HBUtil.getSysdate());
/* 137 */               sess.update(kd01_1);
/*     */             } 
/*     */           } else {
/* 140 */             kd01.setAae016("2");
/* 141 */             kd01.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 142 */             kd01.setAae015(HBUtil.getSysdate());
/* 143 */             sess.update(kd01);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\familyaccountaffirm\FamilyAccountAffirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
