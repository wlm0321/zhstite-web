/*     */ package WEB.com.insigma.siis.local.business.transfer.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC01B;
/*     */ import com.insigma.siis.local.business.transfer.entity.IC88;
/*     */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC88;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.reviewResult.reviewResultForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class reviewResultBS
/*     */ {
/*     */   public void save(reviewResultForm dto) throws AppException {
/*  33 */     IC88 ic88 = new IC88();
/*  34 */     IC01B ic01 = new IC01B();
/*  35 */     CopyIgnoreProperty.copy(dto, ic88);
/*  36 */     CopyIgnoreProperty.copy(ic88, ic01);
/*     */     
/*  38 */     ic88.setAaz341(DateFactory.getAaz341());
/*  39 */     ic01.setAaz340("IC88");
/*  40 */     ic01.setLxhlx("T00021");
/*  41 */     ic01.setAaz341(ic88.getAaz341().toString());
/*     */     
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     sess.save(ic01);
/*  45 */     sess.save(ic88);
/*  46 */     sess.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     List<IC88> li_ic88 = sess.createQuery("from IC88 where aaz002=" + aaz002).list();
/*  53 */     trade(li_ic88.get(0));
/*     */   }
/*     */ 
/*     */   
/*     */   public String trade(IC88 ic88) throws AppException {
/*  58 */     SBPZ_IC88 sbpz_ic88 = new SBPZ_IC88();
/*  59 */     CopyIgnoreProperty.copy(ic88, sbpz_ic88);
/*  60 */     String baowen = "upFile2;," + DateFactory.getAae140My(ic88.getAae140()) + ";#" + "T00021" + ";#" + DateFactory.getXuLieName2("T00021") + ";#";
/*     */ 
/*     */     
/*  63 */     JSONObject msg = new JSONObject();
/*  64 */     Map<String, Object> map3 = new HashMap<String, Object>();
/*  65 */     Map<String, Object> map2 = new HashMap<String, Object>();
/*  66 */     Map<String, Object> map = new HashMap<String, Object>();
/*  67 */     map.put("aae011", ic88.getAae011());
/*  68 */     map.put("aae241", "110");
/*  69 */     map.put("aaz341", ic88.getAaz341().toString());
/*  70 */     map.put("aae140", "110");
/*  71 */     map.put("aac002", ic88.getAac002());
/*  72 */     map.put("aae036", ic88.getAae036().toString());
/*  73 */     if (ic88.getAae013() != null && !ic88.getAae013().equals("")) {
/*  74 */       map.put("aae013", ic88.getAae013());
/*     */     } else {
/*  76 */       map.put("aae013", "");
/*     */     } 
/*  78 */     if (ic88.getAae360() != null && !ic88.getAae360().equals("")) {
/*  79 */       map.put("aae360", ic88.getAae360());
/*     */     } else {
/*  81 */       map.put("aae360", "");
/*     */     } 
/*  83 */     map.put("aae540", ic88.getAae540());
/*  84 */     if (ic88.getAae270() != null && !ic88.getAae270().equals("")) {
/*  85 */       map.put("aae270", ic88.getAae270());
/*     */     } else {
/*  87 */       map.put("aae270", "");
/*     */     } 
/*  89 */     map.put("aab301", ic88.getAab299().toString());
/*  90 */     map.put("aab299", ic88.getAab301().toString());
/*  91 */     map.put("aac003", ic88.getAac003());
/*  92 */     map.put("aac004", ic88.getAac004());
/*  93 */     map.put("aae408", ic88.getAae408());
/*     */     
/*  95 */     List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
/*  96 */     list.add(map);
/*  97 */     map2.put("IC88", list);
/*     */     
/*  99 */     map3.put("date", DateUtil.sysDateToNum().toString());
/* 100 */     map3.put("totalpage", "1");
/* 101 */     map3.put("aae383", "2844");
/* 102 */     map3.put("buzztype", "T00021");
/* 103 */     map3.put("counttotal", "1");
/* 104 */     map3.put("version", "01");
/* 105 */     map3.put("count", "1");
/* 106 */     map3.put("orgid", "330499");
/*     */ 
/*     */     
/* 109 */     msg.accumulate("HEAD", map3);
/* 110 */     msg.accumulate("DATA", map2);
/*     */     
/* 112 */     baowen = String.valueOf(baowen) + msg.toString();
/* 113 */     String tip = (new TaskTimeoutDemo()).jiaoyi(45, baowen);
/* 114 */     if (!tip.equals("鎴愬姛璋冪敤\n"))
/* 115 */       throw new AppException(tip); 
/* 116 */     HBSession sess = HBUtil.getHBSession();
/* 117 */     sess.save(sbpz_ic88);
/* 118 */     sess.flush();
/* 119 */     return tip;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\transfer\bs\reviewResultBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
