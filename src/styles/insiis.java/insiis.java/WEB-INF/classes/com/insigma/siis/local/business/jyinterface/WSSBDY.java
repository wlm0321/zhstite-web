/*     */ package WEB.com.insigma.siis.local.business.jyinterface;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.jyinterface.JYDJDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.JYJCDTO;
/*     */ import com.insigma.siis.local.business.jyinterface.JyInterfaceBS;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class WSSBDY
/*     */ {
/*     */   public static void tongyonjiaoyizhongduan(Long cae001) throws AppException {
/*  26 */     HBSession sess = HBUtil.getHBSession();
/*  27 */     List<Object[]> li = sess.createSQLQuery("select aab001 aaz001, aac001,aae160 from netrep_jxv6.net_ac23@SB_NET_LINK where cae001=" + cae001)
/*  28 */       .list();
/*  29 */     JYJCDTO jyjcdto = new JYJCDTO();
/*  30 */     if (li.size() > 0) {
/*     */       
/*  32 */       if (((Object[])li.get(0))[0] != null && Long.parseLong(((Object[])li.get(0))[0].toString()) != 0L) {
/*  33 */         List<Ae10> li_ae10 = sess.createQuery("from Ae10 where aaz001=" + Long.parseLong(((Object[])li.get(0))[0].toString())).list();
/*  34 */         if (li_ae10.size() == 1) {
/*  35 */           jyjcdto.setIN_AAB004(((Ae10)li_ae10.get(0)).getAab004());
/*     */         }
/*  37 */         List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + Long.parseLong(((Object[])li.get(0))[0].toString())).list();
/*  38 */         if (li_ab01.size() == 1) {
/*  39 */           jyjcdto.setIN_AAB001(((Ab01)li_ab01.get(0)).getAab001());
/*  40 */           jyjcdto.setIN_AAB046(((Ab01)li_ab01.get(0)).getAab030());
/*     */         } 
/*     */       } 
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
/*  53 */       String ac01sql = null;
/*  54 */       if (((Object[])li.get(0))[1] != null && Long.parseLong(((Object[])li.get(0))[1].toString()) != 0L) {
/*  55 */         ac01sql = "from Ac01 where aac001=" + ((Object[])li.get(0))[1].toString();
/*     */       }
/*  57 */       List<Ac01> li_ac01 = sess.createQuery(ac01sql).list();
/*  58 */       if (li_ac01.size() == 1) {
/*  59 */         jyjcdto.setIN_AAC001(((Ac01)li_ac01.get(0)).getEac001());
/*  60 */         jyjcdto.setIN_AAC002(((Ac01)li_ac01.get(0)).getAae135());
/*  61 */         jyjcdto.setIN_AAC003(((Ac01)li_ac01.get(0)).getAac003());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  66 */     if (((Object[])li.get(0))[2] != null) {
/*  67 */       jyjcdto.setIN_BCC13Y(((Object[])li.get(0))[2].toString());
/*     */     }
/*     */     
/*  70 */     jyjcdto.setIN_BCC03X(DateFactory.DateTranString(new Date(), "yyyyMMdd"));
/*  71 */     jyjcdto.setIN_AAE011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  72 */     jyjcdto.setIN_MODSEQ((new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString());
/*  73 */     jyjcdto.setIN_AAB301("330499");
/*  74 */     JyInterfaceBS jibs = new JyInterfaceBS();
/*  75 */     jibs.setJyjcdto(jyjcdto);
/*     */     try {
/*  77 */       System.out.println(jibs.Jy_mainService(jibs.getParam("p_end_jydj"), "p_end_jydj"));
/*  78 */     } catch (Exception e) {
/*  79 */       throw new AppException(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void tongyonjiaoxinzeng(Long cae001, Double aic020, Long aac001, String aac003, String aae135, String eac001) throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     List<Object[]> li = sess.createSQLQuery("select aab001 aaz001, AAB002 aab001, aac001, aac002, aac003, eaa030, eaa031, eac101,aac013,aac011,eac101,aae013 from netrep_jxv6.net_ac21@SB_NET_LINK where cae001=" + 
/*  93 */         cae001).list();
/*  94 */     JYDJDTO dto = new JYDJDTO();
/*  95 */     if (li.size() > 0) {
/*  96 */       if (((Object[])li.get(0))[5] != null) {
/*  97 */         dto.setIN_BCC03Z(((Object[])li.get(0))[5].toString().replaceAll("-", ""));
/*  98 */         dto.setIN_AAE030(((Object[])li.get(0))[5].toString().replaceAll("-", ""));
/*     */       } 
/* 100 */       if (((Object[])li.get(0))[6] != null) {
/* 101 */         dto.setIN_AAE031(((Object[])li.get(0))[6].toString().replaceAll("-", ""));
/*     */       }
/* 103 */       if (((Object[])li.get(0))[7] != null) {
/* 104 */         dto.setIN_AAC030(((Object[])li.get(0))[7].toString());
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 109 */       if (((Object[])li.get(0))[8] != null)
/* 110 */         if (((Object[])li.get(0))[8].toString().equals("3"))
/* 111 */         { dto.setIN_AAC013("2"); }
/* 112 */         else { dto.setIN_AAC013("1"); }
/*     */          
/* 114 */       if (((Object[])li.get(0))[9] != null)
/*     */       {
/* 116 */         dto.setIN_AAC011("10");
/*     */       }
/* 118 */       if (((Object[])li.get(0))[10] != null) {
/* 119 */         dto.setIN_AAC030(((Object[])li.get(0))[10].toString());
/*     */       }
/* 121 */       if (((Object[])li.get(0))[11] != null) {
/* 122 */         dto.setIN_TMP001(((Object[])li.get(0))[11].toString());
/*     */       }
/* 124 */       dto.setIN_AAE011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 125 */       dto.setIN_ACC7G1((String)aic020);
/* 126 */       dto.setIN_AAE041(DateFactory.DateTranString(new Date(), "yyyyMMdd"));
/* 127 */       dto.setIN_MODSEQ((new StringBuilder(String.valueOf(OpLogManager.getOpseno()))).toString());
/* 128 */       dto.setIN_AAB301("330499");
/* 129 */       dto.setIN_BCC9B2("1");
/* 130 */       if (((Object[])li.get(0))[0] != null && Long.parseLong(((Object[])li.get(0))[0].toString()) != 0L) {
/* 131 */         List<Ae10> li_ae10 = sess.createQuery("from Ae10 where aaz001=" + Long.parseLong(((Object[])li.get(0))[0].toString())).list();
/* 132 */         if (li_ae10.size() == 1) {
/* 133 */           dto.setIN_AAB004(((Ae10)li_ae10.get(0)).getAab004());
/*     */         }
/* 135 */         List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + Long.parseLong(((Object[])li.get(0))[0].toString())).list();
/* 136 */         if (li_ab01.size() == 1) {
/* 137 */           dto.setIN_AAB001(((Ab01)li_ab01.get(0)).getAab001());
/* 138 */           dto.setIN_AAB046(((Ab01)li_ab01.get(0)).getAab030());
/*     */         }
/*     */       
/* 141 */       } else if (((Object[])li.get(0))[1] != null && ((Object[])li.get(0))[1].toString().equals("")) {
/* 142 */         List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aab001='" + ((Object[])li.get(0))[0].toString() + "'").list();
/* 143 */         if (li_ab01.size() == 1) {
/* 144 */           dto.setIN_AAB001(((Ab01)li_ab01.get(0)).getAab001());
/* 145 */           dto.setIN_AAB046(((Ab01)li_ab01.get(0)).getAab030());
/*     */           
/* 147 */           List<Ae10> li_ae10 = sess.createQuery("from Ae10 where aaz001=" + ((Ab01)li_ab01.get(0)).getAaz001()).list();
/* 148 */           if (li_ae10.size() == 1) {
/* 149 */             dto.setIN_AAB004(((Ae10)li_ae10.get(0)).getAab004());
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 154 */       String ac01sql = "from Ac01 where aac001=" + aac001;
/* 155 */       List<Ac01> li_ac01 = sess.createQuery(ac01sql).list();
/* 156 */       if (li_ac01.size() == 1) {
/* 157 */         dto.setIN_AAC001(((Ac01)li_ac01.get(0)).getEac001());
/* 158 */         dto.setIN_AAC002(((Ac01)li_ac01.get(0)).getAae135());
/* 159 */         dto.setIN_AAC003(((Ac01)li_ac01.get(0)).getAac003());
/* 160 */         dto.setIN_ACC03G("008");
/*     */       } else {
/* 162 */         dto.setIN_AAC001(eac001);
/* 163 */         dto.setIN_AAC002(aae135);
/* 164 */         dto.setIN_AAC003(aac003);
/* 165 */         dto.setIN_ACC03G("008");
/*     */       } 
/*     */     } 
/* 168 */     JyInterfaceBS jibs = new JyInterfaceBS();
/* 169 */     jibs.setJydjdto(dto);
/*     */     try {
/* 171 */       System.out.println(jibs.Jy_mainService(jibs.getParam("p_begin_jydj"), "p_begin_jydj"));
/* 172 */     } catch (Exception e) {
/*     */ 
/*     */       
/* 175 */       throw new AppException(e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\jyinterface\WSSBDY.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
