/*     */ package WEB.com.insigma.siis.local.business.netdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE10;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NETAE11;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.Net_Ac51;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.netdeclare.netOneTimeMedicalSubsidies.NetOneTimeMedicalSubsidiesForm;
/*     */ import com.insigma.siis.local.module.netdeclare.netOneTimeMedicalSubsidies.Net_ac51DTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetOneTimeMedicalSubsidiesBS
/*     */ {
/*     */   public List<Net_ac51DTO> getNET_AC51(String begindate, String enddate, String aae135, String eac001, String aaz001) throws Exception {
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  30 */     String sql = "select a.cae001,a.aab001,a.aab004,a.aac100,a.aac101,a.aac102,a.aac002,a.eac001,a.aac003,a.aac004,a.aae005,a.alc011,a.alc020,a.alc022,a.alc035,a.alc034,a.ala040,a.aac502,a.aac503,a.aac202,a.elc401,a.aae145,a.aae009,a.eaz049,a.aae010,b.aac001 FROM net_ac51@SB_NET_LINK a,netrep_jxv6.net_ae10@SB_NET_LINK b,ab01 c,ae10 d WHERE a.cae001=b.cae001 AND b.cae002='61' AND b.cae006='2' and b.cae004='1' and c.aaz001=a.aab001 and d.aaz001=c.aaz001";
/*     */ 
/*     */     
/*  33 */     if (begindate != null && !begindate.equals("")) {
/*  34 */       sql = String.valueOf(sql) + " and to_char(b.cae005,'yyyymmdd')>=" + begindate;
/*     */     }
/*  36 */     if (enddate != null && !enddate.equals("")) {
/*  37 */       sql = String.valueOf(sql) + " and to_char(b.cae005,'yyyymmdd')<=" + enddate;
/*     */     }
/*  39 */     if (aae135 != null && !aae135.equals("")) {
/*  40 */       sql = String.valueOf(sql) + " and a.aac002='" + aae135 + "' ";
/*     */     }
/*  42 */     if (eac001 != null && !eac001.equals("")) {
/*  43 */       sql = String.valueOf(sql) + " and a.eac001='" + eac001 + "' ";
/*     */     }
/*  45 */     if (aaz001 != null && !aaz001.equals("")) {
/*  46 */       sql = String.valueOf(sql) + " and a.aab001=" + aaz001;
/*     */     }
/*  48 */     System.out.println(sql);
/*  49 */     List<Object[]> li = sess.createSQLQuery(sql).list();
/*  50 */     List<Net_ac51DTO> li_ac51 = new ArrayList<Net_ac51DTO>();
/*  51 */     String flied = "cae001,aab001,aab004,aac100,aac101,aac102,aac002,eac001,aac003,aac004,aae005,alc011,alc020,alc022,alc035,alc034,ala040,aac502,aac503,aac202,elc401,aae145,aae009,eaz049,aae010,aac001";
/*     */     
/*  53 */     for (int i = 0; i < li.size(); i++) {
/*  54 */       Net_ac51DTO net_ac51 = new Net_ac51DTO();
/*     */       
/*  56 */       sqlresultcopy(flied, li.get(i), net_ac51);
/*  57 */       li_ac51.add(net_ac51);
/*     */     } 
/*  59 */     return li_ac51;
/*     */   }
/*     */   public String save(NetOneTimeMedicalSubsidiesForm form) throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     List<Net_Ac51> li_ac51 = DateFactory.JsonOne(Net_Ac51.class, form.getGrid2Str(), null);
/*  64 */     String str = null;
/*  65 */     for (int i = 0; i < li_ac51.size(); i++) {
/*  66 */       Long long_; ((Net_Ac51)li_ac51.get(i)).setFlag(form.getFlag());
/*  67 */       ((Net_Ac51)li_ac51.get(i)).setAaz002(form.getAaz002());
/*  68 */       ((Net_Ac51)li_ac51.get(i)).setAaz308(BusinessLogBS.initializeBusEvent(form.getAaz002(), "NeAc51"));
/*  69 */       sess.save(li_ac51.get(i));
/*     */       
/*  71 */       NETAE10 net = (NETAE10)sess.get(NETAE10.class, ((Net_Ac51)li_ac51.get(i)).getCae001());
/*  72 */       NETAE11 ae11 = new NETAE11();
/*  73 */       if (form.getFlag().equals("1")) {
/*  74 */         ae11.setCae006("5");
/*  75 */         net.setCAE006("5");
/*  76 */         net.setCAE009("瀹℃牳閫氳繃锛?);
/*     */       } else {
/*  78 */         ae11.setCae006("6");
/*  79 */         net.setCAE006("6");
/*  80 */         net.setCAE009(((Net_Ac51)li_ac51.get(i)).getAae013());
/*     */       } 
/*  82 */       sess.saveOrUpdate(net);
/*  83 */       sess.flush();
/*  84 */       ae11.setCae001(((Net_Ac51)li_ac51.get(i)).getCae001());
/*  85 */       ae11.setCae007(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  86 */       ae11.setCae008(HBUtil.getSysdate());
/*  87 */       sess.saveOrUpdate(ae11);
/*  88 */       sess.flush();
/*  89 */       PrintManager.addBillPrint("JX20800886", "", "CAE001 " + ((Net_Ac51)li_ac51.get(i)).getCae001(), true, 1);
/*  90 */       if (i == 0) {
/*  91 */         long_ = ((Net_Ac51)li_ac51.get(i)).getCae001();
/*     */       } else {
/*  93 */         str = String.valueOf(long_) + "," + ((Net_Ac51)li_ac51.get(i)).getCae001();
/*     */       } 
/*     */     } 
/*  96 */     return str;
/*     */   }
/*     */   public void sqlresultcopy(String shunxu, Object[] fromObj, Object toobj) throws Exception {
/*  99 */     shunxu = shunxu.replaceAll(" ", "");
/* 100 */     Field f = null;
/* 101 */     String[] f_str = shunxu.split(",");
/* 102 */     for (int j = 0; j < f_str.length; j++) {
/* 103 */       f = toobj.getClass().getDeclaredField(f_str[j]);
/*     */       
/* 105 */       f.setAccessible(true);
/* 106 */       if (fromObj[j] != null)
/*     */       {
/*     */ 
/*     */ 
/*     */         
/* 111 */         if (f.getType().getSimpleName().equalsIgnoreCase("long") && 
/* 112 */           fromObj[j].getClass().getSimpleName().equalsIgnoreCase("bigdecimal")) {
/* 113 */           f.set(toobj, Long.valueOf(Long.parseLong(fromObj[j].toString())));
/* 114 */         } else if (f.getType().getSimpleName().equalsIgnoreCase("double") && 
/* 115 */           fromObj[j].getClass().getSimpleName().equalsIgnoreCase("bigdecimal")) {
/* 116 */           f.set(toobj, Double.valueOf(Double.parseDouble(fromObj[j].toString())));
/* 117 */         } else if (f.getType().getSimpleName().equalsIgnoreCase("float") && 
/* 118 */           fromObj[j].getClass().getSimpleName().equalsIgnoreCase("bigdecimal")) {
/* 119 */           f.set(toobj, Float.valueOf(Float.parseFloat(fromObj[j].toString())));
/* 120 */         } else if (f.getType().getSimpleName().equalsIgnoreCase("short") && 
/* 121 */           fromObj[j].getClass().getSimpleName().equalsIgnoreCase("bigdecimal")) {
/* 122 */           f.set(toobj, Short.valueOf(Short.parseShort(fromObj[j].toString())));
/*     */         }
/* 124 */         else if ((f.getType().getSimpleName().equalsIgnoreCase("int") || 
/* 125 */           f.getType().getSimpleName().equalsIgnoreCase("integer")) && 
/* 126 */           fromObj[j].getClass().getSimpleName().equalsIgnoreCase("bigdecimal")) {
/* 127 */           f.set(toobj, Short.valueOf(Short.parseShort(fromObj[j].toString())));
/* 128 */         } else if (f.getType().getSimpleName().equalsIgnoreCase("date") && 
/* 129 */           !fromObj[j].getClass().getSimpleName().equalsIgnoreCase("String")) {
/*     */           
/* 131 */           String str = fromObj[j].toString();
/*     */           
/* 133 */           if (str.length() == 4) {
/* 134 */             f.set(toobj, DateFactory.tranDate(str, "yyyy"));
/*     */           
/*     */           }
/* 137 */           else if (str.length() == 6) {
/* 138 */             f.set(toobj, DateFactory.tranDate(str, "yyyyMM"));
/*     */           
/*     */           }
/* 141 */           else if (str.length() == 7) {
/* 142 */             f.set(toobj, DateFactory.tranDate(str, "yyyy-MM"));
/*     */           
/*     */           }
/* 145 */           else if (str.length() == 8) {
/* 146 */             f.set(toobj, DateFactory.tranDate(str, "yyyyMMdd"));
/*     */           
/*     */           }
/* 149 */           else if (str.length() == 10) {
/* 150 */             f.set(toobj, DateFactory.tranDate(str, "yyyy-MM-dd"));
/*     */           
/*     */           }
/* 153 */           else if (str.length() == 17) {
/* 154 */             f.set(toobj, DateFactory.tranDate(str, "yyyyMMdd HH:mm:ss"));
/*     */           
/*     */           }
/* 157 */           else if (str.length() == 19) {
/* 158 */             f.set(toobj, DateFactory.tranDate(str, "yyyy-MM-dd HH:mm:ss"));
/*     */           }
/*     */         
/*     */         }
/* 162 */         else if (f.getType().getSimpleName().equalsIgnoreCase("String") && fromObj[j].getClass().getSimpleName() != null && 
/* 163 */           fromObj[j].getClass().getSimpleName().equalsIgnoreCase("date")) {
/* 164 */           f.set(toobj, DateFactory.DateTranString((Date)fromObj[j], "yyyy-MM-dd HH:mm:ss"));
/*     */         } else {
/*     */           
/* 167 */           f.set(toobj, fromObj[j].toString());
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\netdeclare\bs\NetOneTimeMedicalSubsidiesBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
