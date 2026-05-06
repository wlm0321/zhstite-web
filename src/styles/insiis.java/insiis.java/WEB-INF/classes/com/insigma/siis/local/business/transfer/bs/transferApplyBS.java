/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.entity.BptIc87;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC87;
/*     */ import com.insigma.siis.local.business.transfer.util.CreatOne;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.transferApply.IC87DTO;
/*     */ import com.insigma.siis.local.module.transfer.transferApply.transferApplyForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class transferApplyBS
/*     */ {
/*     */   public String save(transferApplyForm form) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     if (form.getStr2().equals("") || form.getStr2() == null) throw new AppException("鏈€変笅杞戒汉鍛?); 
/*  31 */     CreatOne<IC87DTO> co = new CreatOne();
/*  32 */     List<IC87DTO> li = null;
/*     */     try {
/*  34 */       li = co.JSONCreate1(form.getStr2(), IC87DTO.class, "f");
/*  35 */     } catch (Exception e) {
/*     */       
/*  37 */       throw new AppException("淇℃伅杞寲閿欒");
/*     */     } 
/*  39 */     BptIc87 ic87 = new BptIc87();
/*  40 */     for (int i = 0; i < li.size(); i++) {
/*  41 */       List<BptIc87> li_ic87 = sess.createQuery("from BptIc87 where aaz341 ='" + ((IC87DTO)li.get(i)).getAaz341() + "'").list();
/*  42 */       if (li_ic87.size() > 0) throw new AppException(String.valueOf(((IC87DTO)li.get(i)).getAaz341()) + "璇ョ郴缁熻窡韪彿宸茬粡涓嬭浇"); 
/*  43 */       Long aaz308 = BusinessLogBS.initializeBusEvent(form.getAaz002(), "BPT_IC");
/*  44 */       ((IC87DTO)li.get(i)).setAaz002(form.getAaz002());
/*  45 */       ((IC87DTO)li.get(i)).setAaz308(aaz308);
/*  46 */       IC01B ic01 = new IC01B();
/*  47 */       CopyIgnoreProperty.copy(li.get(i), ic01);
/*  48 */       ic01.setLxhlx("T00012");
/*  49 */       ic01.setAaz340("BptIc87");
/*  50 */       sess.save(ic01);
/*     */       
/*  52 */       CopyIgnoreProperty.copy(li.get(i), ic87);
/*  53 */       ic87.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  54 */       sess.save(ic87);
/*  55 */       sess.flush();
/*     */     } 
/*     */     
/*  58 */     return null;
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  62 */     HBSession sess = HBUtil.getHBSession();
/*  63 */     List<BptIc87> li_ic87 = sess.createQuery("from BptIc87 where aaz002=" + aaz002).list();
/*  64 */     jiaoyi(li_ic87);
/*     */   }
/*     */   public String jiaoyi(List<BptIc87> li_ic87) throws AppException {
/*  67 */     HBSession sess = HBUtil.getHBSession();
/*  68 */     SBPZ_IC87 sbpz_ic87 = new SBPZ_IC87();
/*  69 */     for (int i = 0; i < li_ic87.size(); i++) {
/*  70 */       CopyIgnoreProperty.copy(li_ic87.get(i), sbpz_ic87);
/*  71 */       String baowen = "downFile2;,falgDown;!" + DateFactory.getAae140My(((BptIc87)li_ic87.get(i)).getAae140()) + 
/*  72 */         ";#" + DateFactory.getXuLieName2("C03011") + ";#";
/*     */ 
/*     */       
/*  75 */       JSONObject msg = new JSONObject();
/*  76 */       Map<String, Object> map3 = new HashMap<String, Object>();
/*  77 */       Map<String, Object> map2 = new HashMap<String, Object>();
/*  78 */       Map<String, Object> map = new HashMap<String, Object>();
/*  79 */       map.put("aae013", "");
/*  80 */       map.put("aae036", DateFactory.nowDate("yyyyMMdd"));
/*  81 */       map.put("aab299", ((BptIc87)li_ic87.get(i)).getAab301().toString());
/*  82 */       map.put("aaz341", ((BptIc87)li_ic87.get(i)).getAaz341().toString());
/*  83 */       map.put("aae011", ((BptIc87)li_ic87.get(i)).getAae011());
/*  84 */       map.put("aae241", "110");
/*  85 */       map.put("aab301", ((BptIc87)li_ic87.get(i)).getAab299().toString());
/*  86 */       map.put("aaz345", ((BptIc87)li_ic87.get(i)).getAaz341().toString());
/*  87 */       map.put("aae140", "110");
/*  88 */       map.put("aae803", "T0001");
/*     */       
/*  90 */       List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
/*  91 */       list.add(map);
/*  92 */       map2.put("AE90", list);
/*     */       
/*  94 */       map3.put("buzztype", "C03011");
/*  95 */       map3.put("count", "1");
/*  96 */       map3.put("orgid", "330499");
/*  97 */       map3.put("counttotal", "1");
/*  98 */       map3.put("date", DateUtil.sysDateToNum().toString());
/*  99 */       map3.put("aae383", "2844");
/* 100 */       map3.put("version", "02");
/*     */ 
/*     */       
/* 103 */       msg.accumulate("DATA", map2);
/* 104 */       msg.accumulate("HEAD", map3);
/* 105 */       baowen = String.valueOf(baowen) + msg.toString();
/* 106 */       TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 107 */       String tip = ttod.jiaoyi(45, baowen);
/* 108 */       if (!tip.equals("宸蹭笅杞絓n")) throw new AppException(String.valueOf(tip) + "閿欒绯荤粺鍙? + ((BptIc87)li_ic87.get(i)).getAaz341()); 
/* 109 */       sess.save(sbpz_ic87);
/*     */     } 
/* 111 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\transferApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
