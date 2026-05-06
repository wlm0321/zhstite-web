/*     */ package WEB.com.insigma.siis.local.business.agentgrant.register;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.agentgrant.entity.Df01;
/*     */ import com.insigma.siis.local.business.agentgrant.entity.Df04;
/*     */ import com.insigma.siis.local.business.agentgrant.entity.Df05;
/*     */ import com.insigma.siis.local.business.agentgrant.register.CheckInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab52;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.agentgrant.register.RegisterForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RegisterBS
/*     */ {
/*     */   public void save(RegisterForm from) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     CreatOne<Df01> co = new CreatOne();
/*  31 */     Long aaz002 = BusinessLogBS.initializeBusLog("A14925", "1");
/*  32 */     List<Df01> li = null;
/*     */     try {
/*  34 */       li = co.JSONCreate1(from.getSaveDate(), Df01.class, "");
/*  35 */     } catch (Exception e) {
/*     */       
/*  37 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  39 */     sess.createSQLQuery("delete from Df01 where aae100='1'").executeUpdate();
/*  40 */     sess.flush();
/*  41 */     for (int i = 0; i < li.size(); i++) {
/*  42 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "Df05");
/*  43 */       Df05 df05 = new Df05();
/*  44 */       Df04 df04 = new Df04();
/*  45 */       ((Df01)li.get(i)).setAae116("0");
/*  46 */       ((Df01)li.get(i)).setAae145("21");
/*  47 */       ((Df01)li.get(i)).setEae003("86");
/*  48 */       ((Df01)li.get(i)).setAae100("0");
/*  49 */       CopyIgnoreProperty.copy(li.get(i), df05);
/*  50 */       CopyIgnoreProperty.copy(li.get(i), df04);
/*  51 */       df04.setAae003(new Date());
/*  52 */       df05.setAaz308(aaz308);
/*  53 */       df05.setAdf050("01");
/*  54 */       df05.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  55 */       df05.setAae013("浠ｅ彂浜哄憳鐧昏");
/*  56 */       df05.setAae035(DateFactory.DateTranLong8(new Date()));
/*  57 */       df05.setAae036(new Date());
/*  58 */       df05.setAae160("浠ｅ彂浜哄憳鐧昏");
/*  59 */       sess.save(df04);
/*  60 */       sess.save(df05);
/*  61 */       ((Df01)li.get(i)).setEae008(((Df01)li.get(i)).getEae007());
/*  62 */       sess.save(li.get(i));
/*     */     } 
/*     */   }
/*     */   public List<CheckInfoDTO> checkinfo(String info) {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     List<CheckInfoDTO> li = DateFactory.JsonOne(CheckInfoDTO.class, info, "");
/*  68 */     for (int i = 0; i < li.size(); i++) {
/*  69 */       List<Ac01> li_ac01 = sess.createQuery(" from Ac01 where aae135='" + ((CheckInfoDTO)li.get(i)).getAae135() + "' and aac003='" + ((CheckInfoDTO)li.get(i)).getAac003() + "'").list();
/*  70 */       if (li_ac01.size() > 0) {
/*  71 */         ((CheckInfoDTO)li.get(i)).setAac001(((Ac01)li_ac01.get(0)).getAac001());
/*  72 */         ((CheckInfoDTO)li.get(i)).setEac001(((Ac01)li_ac01.get(0)).getEac001());
/*  73 */         ((CheckInfoDTO)li.get(i)).setAac004(((Ac01)li_ac01.get(0)).getAac004());
/*  74 */         ((CheckInfoDTO)li.get(i)).setAac007((String)((Ac01)li_ac01.get(0)).getAac007());
/*  75 */         ((CheckInfoDTO)li.get(i)).setAac006((String)((Ac01)li_ac01.get(0)).getAac006());
/*     */       } else {
/*  77 */         ((CheckInfoDTO)li.get(i)).setErr("绯荤粺娌℃湁璇ヤ汉鍛樻垨鑰呰韩浠借瘉銆佸鍚嶆湁璇?);
/*     */         i++;
/*     */       } 
/*  80 */       List<Df01> li_df01 = sess.createQuery(" from Df01 where aae100='0' and aac001=" + ((CheckInfoDTO)li.get(i)).getAac001()).list();
/*  81 */       if (li_df01.size() > 0) {
/*  82 */         ((CheckInfoDTO)li.get(i)).setErr("璇ヤ汉鍛樺凡鍋氳繃鐧昏");
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  88 */       List<Ac60> li_ac60 = sess.createQuery("from Ac60 where eae003 in('11') and aac001=" + ((CheckInfoDTO)li.get(i)).getAac001()).list();
/*  89 */       if (li_ac60.size() < 0) {
/*  90 */         li_ac60 = sess.createQuery("from Ac60 where eae003 in('10') and aac001=" + ((CheckInfoDTO)li.get(i)).getAac001()).list();
/*     */       }
/*  92 */       if (li_ac60.size() > 0) {
/*     */ 
/*     */ 
/*     */         
/*  96 */         if (((CheckInfoDTO)li.get(i)).getAae010() == null || ((CheckInfoDTO)li.get(i)).getAae010().trim().equals("")) {
/*  97 */           ((CheckInfoDTO)li.get(i)).setAae010(((Ac60)li_ac60.get(0)).getAae010());
/*     */         }
/*     */         
/* 100 */         if (((CheckInfoDTO)li.get(i)).getEaz049() == null || ((CheckInfoDTO)li.get(i)).getEaz049().trim().equals("")) {
/* 101 */           ((CheckInfoDTO)li.get(i)).setEaz049(((Ac60)li_ac60.get(0)).getEaz049());
/* 102 */           ((CheckInfoDTO)li.get(i)).setAae008(Long.valueOf(Long.parseLong(((Ac60)li_ac60.get(0)).getAae008())));
/*     */         } else {
/* 104 */           List<Ab52> li_ab52 = sess.createQuery("from Ab52 where aaa100='1' and eaz073='" + ((CheckInfoDTO)li.get(i)).getEaz049() + "'").list();
/* 105 */           if (li_ab52.size() > 0) {
/* 106 */             ((CheckInfoDTO)li.get(i)).setAae008(Long.valueOf(Long.parseLong(((Ab52)li_ab52.get(0)).getAae008())));
/*     */           } else {
/* 108 */             ((CheckInfoDTO)li.get(i)).setErr("璇ヤ汉鍛橀摱琛屽悕绉伴敊璇垨涓嶅湪鏈嶅姟鍖哄唴锛岄粯璁ゅ彇鍏昏€佸緟閬囦俊鎭?);
/* 109 */             ((CheckInfoDTO)li.get(i)).setEaz049(((Ac60)li_ac60.get(0)).getEaz049());
/* 110 */             ((CheckInfoDTO)li.get(i)).setAae008(Long.valueOf(Long.parseLong(((Ac60)li_ac60.get(0)).getAae008())));
/*     */           } 
/*     */         } 
/* 113 */         if (((CheckInfoDTO)li.get(i)).getAae009() == null || ((CheckInfoDTO)li.get(i)).getAae009().trim().equals("")) {
/* 114 */           ((CheckInfoDTO)li.get(i)).setAae009(((Ac60)li_ac60.get(0)).getAae009());
/*     */         }
/* 116 */         if (((CheckInfoDTO)li.get(i)).getEac014() == null || ((CheckInfoDTO)li.get(i)).getEac014().trim().equals("")) {
/* 117 */           ((CheckInfoDTO)li.get(i)).setEac014(((Ac60)li_ac60.get(0)).getEac014());
/*     */         }
/* 119 */         if (((CheckInfoDTO)li.get(i)).getEac016() == null || ((CheckInfoDTO)li.get(i)).getEac016().trim().equals("")) {
/* 120 */           ((CheckInfoDTO)li.get(i)).setEac016(((Ac60)li_ac60.get(0)).getEac016());
/*     */         }
/* 122 */         if (((CheckInfoDTO)li.get(i)).getEac015() == null || ((CheckInfoDTO)li.get(i)).getEac015().trim().equals("")) {
/* 123 */           ((CheckInfoDTO)li.get(i)).setEac015(((Ac60)li_ac60.get(0)).getEac015());
/*     */         }
/* 125 */         if (((CheckInfoDTO)li.get(i)).getAab001() == null || ((CheckInfoDTO)li.get(i)).getAab001().trim().equals("")) {
/* 126 */           List<Ab01> li_ab01 = sess.createQuery(" from Ab01 where aaz001='" + ((Ac60)li_ac60.get(0)).getAaz001() + "'").list();
/* 127 */           List<Ae10> li_ae10 = sess.createQuery(" from Ae10 where aaz001='" + ((Ac60)li_ac60.get(0)).getAaz001() + "'").list();
/* 128 */           ((CheckInfoDTO)li.get(i)).setAab001(((Ab01)li_ab01.get(0)).getAab001());
/* 129 */           ((CheckInfoDTO)li.get(i)).setAab004(((Ae10)li_ae10.get(0)).getAab004());
/* 130 */           ((CheckInfoDTO)li.get(i)).setAaz001(((Ab01)li_ab01.get(0)).getAaz001());
/*     */         } else {
/* 132 */           List<Ab01> li_ab01 = sess.createQuery(" from Ab01 where aab001='" + ((CheckInfoDTO)li.get(i)).getAab001() + "'").list();
/* 133 */           if (li_ab01.size() > 0) {
/* 134 */             List<Ae10> li_ae10 = sess.createQuery(" from Ae10 where aaz001='" + ((Ab01)li_ab01.get(0)).getAaz001() + "'").list();
/* 135 */             ((CheckInfoDTO)li.get(i)).setAab004(((Ae10)li_ae10.get(0)).getAab004());
/* 136 */             ((CheckInfoDTO)li.get(i)).setAaz001(((Ab01)li_ab01.get(0)).getAaz001());
/*     */           } else {
/* 138 */             ((CheckInfoDTO)li.get(i)).setErr("鍗曚綅缂栫爜鏈夎");
/*     */           } 
/*     */         } 
/*     */         
/* 142 */         ((CheckInfoDTO)li.get(i)).setEab009(((Ac60)li_ac60.get(0)).getEab009());
/* 143 */         ((CheckInfoDTO)li.get(i)).setEab030(((Ac60)li_ac60.get(0)).getEab030());
/* 144 */         ((CheckInfoDTO)li.get(i)).setAae005(((Ac60)li_ac60.get(0)).getAae005());
/* 145 */         ((CheckInfoDTO)li.get(i)).setAae006(((Ac60)li_ac60.get(0)).getAae006());
/* 146 */         ((CheckInfoDTO)li.get(i)).setAae007(((Ac60)li_ac60.get(0)).getAae007());
/*     */       } else {
/*     */         
/* 149 */         if (((CheckInfoDTO)li.get(i)).getAae010() == null || ((CheckInfoDTO)li.get(i)).getAae010().trim().equals("")) {
/* 150 */           ((CheckInfoDTO)li.get(i)).setErr("璇ヤ汉鍛樻病鏈夊吇鑰佸緟閬囪濉啓閾惰甯愬彿");
/*     */         }
/* 152 */         if (((CheckInfoDTO)li.get(i)).getEaz049() == null || ((CheckInfoDTO)li.get(i)).getEaz049().trim().equals("")) {
/* 153 */           ((CheckInfoDTO)li.get(i)).setErr("璇ヤ汉鍛樻病鏈夊吇鑰佸緟閬囪濉啓寮€鎴烽摱琛屽悕绉?);
/*     */         } else {
/* 155 */           List<Ab52> li_ab52 = sess.createQuery("from Ab52 where aaa100='1' and eaz073='" + ((CheckInfoDTO)li.get(i)).getEaz049() + "'").list();
/* 156 */           if (li_ab52.size() > 0) {
/* 157 */             ((CheckInfoDTO)li.get(i)).setAae008(Long.valueOf(Long.parseLong(((Ab52)li_ab52.get(0)).getAae008())));
/*     */           } else {
/* 159 */             ((CheckInfoDTO)li.get(i)).setErr("璇ヤ汉鍛橀摱琛屽悕绉伴敊璇垨涓嶅湪鏈嶅姟鍖哄唴");
/*     */           } 
/*     */         } 
/* 162 */         if (((CheckInfoDTO)li.get(i)).getAae009() == null || ((CheckInfoDTO)li.get(i)).getAae009().trim().equals("")) {
/* 163 */           ((CheckInfoDTO)li.get(i)).setErr("璇ヤ汉鍛樻病鏈夊吇鑰佸緟閬囪濉啓閾惰璐︽埛鍚嶇О");
/*     */         }
/* 165 */         if (((CheckInfoDTO)li.get(i)).getEac014() == null || ((CheckInfoDTO)li.get(i)).getEac014().trim().equals("")) {
/* 166 */           ((CheckInfoDTO)li.get(i)).setErr("璇ヤ汉鍛樻病鏈夊吇鑰佸緟閬囪濉啓鏀舵浜哄鍚?);
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 174 */         if (((CheckInfoDTO)li.get(i)).getAab001() == null || ((CheckInfoDTO)li.get(i)).getAab001().trim().equals("")) {
/* 175 */           ((CheckInfoDTO)li.get(i)).setErr("璇ヤ汉鍛樻病鏈夊吇鑰佸緟閬囪濉啓鍗曚綅缂栫爜");
/*     */         } else {
/* 177 */           List<Ab01> li_ab01 = sess.createQuery(" from Ab01 where aaz001='" + ((CheckInfoDTO)li.get(i)).getAab001() + "'").list();
/* 178 */           if (li_ab01.size() > 0) {
/* 179 */             List<Ae10> li_ae10 = sess.createQuery(" from Ae10 where aaz001='" + ((Ab01)li_ab01.get(0)).getAaz001() + "'").list();
/* 180 */             ((CheckInfoDTO)li.get(i)).setAab001(((Ab01)li_ab01.get(0)).getAab001());
/* 181 */             ((CheckInfoDTO)li.get(i)).setAab004(((Ae10)li_ae10.get(0)).getAab004());
/* 182 */             ((CheckInfoDTO)li.get(i)).setAaz001(((Ab01)li_ab01.get(0)).getAaz001());
/*     */           } else {
/* 184 */             ((CheckInfoDTO)li.get(i)).setErr("鍗曚綅缂栫爜鏈夎");
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 193 */       if (((CheckInfoDTO)li.get(i)).getEae007() == null || ((CheckInfoDTO)li.get(i)).getEae007().longValue() == 0L) {
/* 194 */         ((CheckInfoDTO)li.get(i)).setEae007(DateFactory.DateTranLong6(new Date()));
/* 195 */       } else if (((CheckInfoDTO)li.get(i)).getEae007().longValue() / 100L < 1900L || ((CheckInfoDTO)li.get(i)).getEae007().longValue() / 100L > 2999L || ((CheckInfoDTO)li.get(i)).getEae007().longValue() % 100L > 12L || ((CheckInfoDTO)li.get(i)).getEae007().longValue() % 100L < 1L) {
/* 196 */         ((CheckInfoDTO)li.get(i)).setErr(String.valueOf(((CheckInfoDTO)li.get(i)).getErr()) + "鏃堕棿鏈夎锛屾牸寮忎緥濡傦細201801");
/*     */       } 
/* 198 */       ((CheckInfoDTO)li.get(i)).setAae116("0");
/* 199 */       ((CheckInfoDTO)li.get(i)).setAae145("21");
/* 200 */       ((CheckInfoDTO)li.get(i)).setEae003("86");
/* 201 */       if (((CheckInfoDTO)li.get(i)).getErr() == null || ((CheckInfoDTO)li.get(i)).getErr().trim().equals("")) {
/* 202 */         ((CheckInfoDTO)li.get(i)).setIsselect(Boolean.valueOf(true));
/*     */       } else {
/* 204 */         ((CheckInfoDTO)li.get(i)).setIsselect(Boolean.valueOf(false));
/*     */       } 
/*     */     } 
/* 207 */     return li;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\agentgrant\register\RegisterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
