/*     */ package WEB.com.insigma.siis.local.module.financemgmt.makeVoucher_chx;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad15;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf7;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf7_chxpz;
/*     */ import com.insigma.siis.local.module.financemgmt.makeVoucher_chx.MakeVoucherDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MakeVoucher_chxVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void save(MakeVoucherDTO dto) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     JSONArray gridList = JSONArray.fromObject(dto.getGridData());
/*  33 */     for (int i = 0; i < gridList.size(); i++) {
/*  34 */       JSONObject jObj = gridList.getJSONObject(i);
/*  35 */       boolean checked = jObj.getBoolean("check");
/*  36 */       SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/*  37 */       if (checked) {
/*  38 */         Adf7 adf7 = (Adf7)sess.load(Adf7.class, Long.valueOf(jObj.getLong("ezd001")));
/*  39 */         Adf7_chxpz adf7_chxpz = new Adf7_chxpz();
/*  40 */         CopyEventBean.copy(adf7, adf7_chxpz);
/*  41 */         adf7_chxpz.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/*  42 */         sess.save(adf7_chxpz);
/*  43 */         Ad13 ad13 = new Ad13();
/*  44 */         ad13.setEad028(Long.valueOf(jObj.getLong("ead028")));
/*  45 */         ad13.setEad030(Long.valueOf(jObj.getLong("ead030")));
/*  46 */         ad13.setAaa121(jObj.getString("aaa121"));
/*  47 */         ad13.setEad130(jObj.getString("ead130"));
/*  48 */         ad13.setEad040(jObj.getString("ead040"));
/*  49 */         ad13.setEad041(Double.valueOf(jObj.getDouble("ead041")));
/*  50 */         ad13.setEad014(Long.valueOf(jObj.getLong("ead014")));
/*  51 */         ad13.setAae008(jObj.getString("aae008"));
/*  52 */         ad13.setAae010(jObj.getString("aae010"));
/*  53 */         ad13.setAae009(jObj.getString("aae009"));
/*  54 */         ad13.setEaz050(jObj.getString("eaz050").equals("") ? null : Long.valueOf(jObj.getLong("eaz050")));
/*     */         try {
/*  56 */           ad13.setEad131(sdf.parse(jObj.getString("ead131")));
/*  57 */           ad13.setAae036(sdf.parse(jObj.getString("aae036")));
/*  58 */         } catch (Exception e) {
/*  59 */           throw new AppException("鏃ユ湡杞崲鍑洪敊");
/*     */         } 
/*  61 */         ad13.setEad005(jObj.getString("ead005"));
/*  62 */         ad13.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*  63 */         ad13.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  64 */         ad13.setAae011(jObj.getString("aae011"));
/*     */         
/*  66 */         ad13.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/*  67 */         ad13.setAae013(jObj.getString("aae013"));
/*  68 */         ad13.setEaz052s(jObj.getString("eaz052s"));
/*  69 */         ad13.setEzd405(jObj.getString("ezd405"));
/*  70 */         sess.save(ad13);
/*  71 */         Ad15 ad15 = new Ad15();
/*  72 */         ad15.setEad141(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_ead141"))));
/*  73 */         ad15.setEad028(ad13.getEad028());
/*  74 */         ad15.setEad142("杩戜翰灞炴姢鐞嗚垂");
/*  75 */         ad15.setEad004("5010401");
/*  76 */         ad15.setEad143(ad13.getEad041());
/*  77 */         ad15.setEad144(Double.valueOf(0.0D));
/*  78 */         ad15.setEad149("1");
/*  79 */         sess.save(ad15);
/*  80 */         Ad15 ad15_4 = new Ad15();
/*  81 */         ad15_4.setEad141(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_ead141"))));
/*  82 */         ad15_4.setEad028(ad13.getEad028());
/*  83 */         ad15_4.setEad142("璐㈡斂闆朵綑棰濊处鎴?);
/*  84 */         ad15_4.setEad004("106");
/*  85 */         ad15_4.setEad143(ad13.getEad041());
/*  86 */         ad15_4.setEad144(Double.valueOf(0.0D));
/*  87 */         ad15_4.setEad149("1");
/*  88 */         sess.save(ad15_4);
/*  89 */         Ad15 ad15_2 = new Ad15();
/*  90 */         ad15_2.setEad141(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_ead141"))));
/*  91 */         ad15_2.setEad028(ad13.getEad028());
/*  92 */         ad15_2.setEad142("璐㈡斂涓撴埛瀛樻");
/*  93 */         ad15_2.setEad004("104");
/*  94 */         ad15_2.setEad143(Double.valueOf(0.0D));
/*  95 */         ad15_2.setEad144(ad13.getEad041());
/*  96 */         ad15_2.setEad149("1");
/*  97 */         sess.save(ad15_2);
/*  98 */         Ad15 ad15_3 = new Ad15();
/*  99 */         ad15_3.setEad141(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_ead141"))));
/* 100 */         ad15_3.setEad028(ad13.getEad028());
/* 101 */         ad15_3.setEad142("璐㈡斂闆朵綑棰濊处鎴?" + ad13.getAae009());
/* 102 */         ad15_3.setEad004("106");
/* 103 */         ad15_3.setEad143(Double.valueOf(0.0D));
/* 104 */         ad15_3.setEad144(ad13.getEad041());
/* 105 */         ad15_3.setEad149("1");
/* 106 */         sess.save(ad15_3);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public List<MakeVoucherDTO> query(MakeVoucherDTO dto) throws AppException {
/* 113 */     String sql = "select ezd001,sq_ead028.nextval ead028,0 ead030,'CH0001' aaa121,'1' ead130,'103' EAD040,a.money EAD041,'961' EAD014,(Select AAA103 from V_aa10 Where aaa100='AAE008' And AAA102=a.recebanknodename) AAE008,a.recebankacc AAE010,a.receaccname AAE009,Null EAZ050,to_char(Sysdate,'yyyymmdd') EAD131,'008' EAD005,0 AAZ001,0 aac001,'admin' AAE011,to_char(Sysdate,'yyyymmdd') AAE036,sq_aaz308.nextval aaz308, Null AAE013,null eaz052s,null ezd405 from adf7 a where 1=1 and a.balanceproject='090002##41525##1' And a.resultcode='1' and not exists (select 1 from adf7_chxpz b where b.ezd001=a.ezd001)";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 121 */     if (dto.getTransdate_beg() != null && !dto.getTransdate_beg().equals("")) {
/* 122 */       sql = String.valueOf(sql) + " and to_char(a.transdate,'yyyymmdd') >=" + dto.getTransdate_beg().replaceAll("-", "");
/*     */     }
/* 124 */     if (dto.getTransdate_end() != null && !dto.getTransdate_end().equals("")) {
/* 125 */       sql = String.valueOf(sql) + " and to_char(a.transdate,'yyyymmdd') <=" + dto.getTransdate_end().replaceAll("-", "");
/*     */     }
/* 127 */     if (dto.getTransno() != null && !dto.getTransno().equals("")) {
/* 128 */       sql = String.valueOf(sql) + " and a.transno=UPPER('" + dto.getTransno() + "')";
/*     */     }
/*     */     
/* 131 */     HBSession sess = HBUtil.getHBSession();
/* 132 */     CommonQueryBS query = new CommonQueryBS();
/* 133 */     query.setConnection(sess.connection());
/* 134 */     query.setQuerySQL(sql.toString());
/*     */     
/* 136 */     Vector<?> vector = query.query();
/* 137 */     Iterator<?> iterator = vector.iterator();
/* 138 */     List<MakeVoucherDTO> outlist = new ArrayList<MakeVoucherDTO>();
/* 139 */     while (iterator.hasNext()) {
/* 140 */       HashMap tmp = (HashMap)iterator.next();
/* 141 */       MakeVoucherDTO outdto = new MakeVoucherDTO();
/* 142 */       CopyIgnoreProperty.copyHashMap(tmp, outdto);
/* 143 */       outlist.add(outdto);
/*     */     } 
/* 145 */     return outlist;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\makeVoucher_chx\MakeVoucher_chxVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
