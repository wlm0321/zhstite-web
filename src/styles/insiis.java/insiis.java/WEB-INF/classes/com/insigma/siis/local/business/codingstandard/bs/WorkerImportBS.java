/*     */ package WEB.com.insigma.siis.local.business.codingstandard.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.codingstandard.entity.Gb06;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.codingstandard.workerimport.WorkerImportDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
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
/*     */ public class WorkerImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<WorkerImportDTO> check(String listData) throws AppException {
/*  29 */     List<WorkerImportDTO> batchList = new ArrayList<WorkerImportDTO>();
/*  30 */     JSONArray list = JSONArray.fromObject(listData);
/*  31 */     for (int i = 0; i < list.size(); i++) {
/*  32 */       JSONObject jObj = list.getJSONObject(i);
/*  33 */       boolean checked = jObj.getBoolean("check");
/*  34 */       if (checked) {
/*  35 */         WorkerImportDTO dto = new WorkerImportDTO();
/*  36 */         StringBuffer error = new StringBuffer();
/*  37 */         dto.setCheck(Boolean.valueOf(true));
/*     */         
/*  39 */         if (jObj.containsKey("gaf001") && jObj.getString("gaf001").trim().length() != 0) {
/*  40 */           dto.setGaf001(jObj.getString("gaf001"));
/*     */         } else {
/*  42 */           error.append("鍗曚綅鍚嶇О涓嶈兘涓虹┖!");
/*  43 */           dto.setCheck(Boolean.valueOf(false));
/*  44 */           dto.setError(error.toString());
/*  45 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  48 */         if (jObj.containsKey("gaf002") && jObj.getString("gaf002").trim().length() != 0) {
/*  49 */           dto.setGaf002(jObj.getString("gaf002"));
/*     */         } else {
/*  51 */           error.append("浜哄憳缂栫爜涓嶈兘涓虹┖!");
/*  52 */           dto.setCheck(Boolean.valueOf(false));
/*  53 */           dto.setError(error.toString());
/*  54 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  57 */         if (jObj.containsKey("gaf003") && jObj.getString("gaf003").trim().length() != 0) {
/*  58 */           dto.setGaf003(jObj.getString("gaf003"));
/*     */         } else {
/*  60 */           error.append("濮撳悕涓嶈兘涓虹┖!");
/*  61 */           dto.setCheck(Boolean.valueOf(false));
/*  62 */           dto.setError(error.toString());
/*  63 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  66 */         if (jObj.containsKey("gaf004") && jObj.getString("gaf004").trim().length() != 0) {
/*  67 */           dto.setGaf004(jObj.getString("gaf004"));
/*     */         } else {
/*  69 */           error.append("璇佷欢绫诲瀷涓嶈兘涓虹┖!");
/*  70 */           dto.setCheck(Boolean.valueOf(false));
/*  71 */           dto.setError(error.toString());
/*  72 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  75 */         if (jObj.containsKey("gaf005") && jObj.getString("gaf005").trim().length() != 0) {
/*  76 */           dto.setGaf005(jObj.getString("gaf005"));
/*     */         } else {
/*  78 */           error.append("璇佷欢鍙风爜涓嶈兘涓虹┖!");
/*  79 */           dto.setCheck(Boolean.valueOf(false));
/*  80 */           dto.setError(error.toString());
/*  81 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  84 */         if (jObj.containsKey("gaf006") && jObj.getString("gaf006").trim().length() != 0) {
/*  85 */           dto.setGaf006(jObj.getString("gaf006"));
/*     */         } else {
/*  87 */           error.append("鎬у埆涓嶈兘涓虹┖!");
/*  88 */           dto.setCheck(Boolean.valueOf(false));
/*  89 */           dto.setError(error.toString());
/*  90 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  93 */         if (jObj.containsKey("gaf007") && jObj.getString("gaf007").trim().length() != 0) {
/*  94 */           dto.setGaf007(jObj.getString("gaf007"));
/*     */         } else {
/*  96 */           dto.setGaf007("");
/*     */         } 
/*  98 */         if (jObj.containsKey("gaf008") && jObj.getString("gaf008").trim().length() != 0) {
/*  99 */           dto.setGaf008(jObj.getString("gaf008"));
/*     */         } else {
/* 101 */           error.append("鏀挎不闈㈣矊涓嶈兘涓虹┖!");
/* 102 */           dto.setCheck(Boolean.valueOf(false));
/* 103 */           dto.setError(error.toString());
/* 104 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 107 */         if (jObj.containsKey("gaf009") && jObj.getString("gaf009").trim().length() != 0) {
/* 108 */           dto.setGaf009(jObj.getString("gaf009"));
/*     */         } else {
/* 110 */           error.append("瀛﹀巻涓嶈兘涓虹┖!");
/* 111 */           dto.setCheck(Boolean.valueOf(false));
/* 112 */           dto.setError(error.toString());
/* 113 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 116 */         if (jObj.containsKey("gaf010") && jObj.getString("gaf010").trim().length() != 0) {
/* 117 */           dto.setGaf010(jObj.getString("gaf010"));
/*     */         } else {
/* 119 */           error.append("涓撲笟涓嶈兘涓虹┖!");
/* 120 */           dto.setCheck(Boolean.valueOf(false));
/* 121 */           dto.setError(error.toString());
/* 122 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 125 */         if (jObj.containsKey("gaf011") && jObj.getString("gaf011").trim().length() != 0) {
/* 126 */           dto.setGaf011(jObj.getString("gaf011"));
/*     */         } else {
/* 128 */           dto.setGaf011("");
/*     */         } 
/* 130 */         if (jObj.containsKey("gaf012") && jObj.getString("gaf012").trim().length() != 0) {
/* 131 */           dto.setGaf012(jObj.getString("gaf012"));
/*     */         } else {
/* 133 */           dto.setGaf012("");
/*     */         } 
/* 135 */         if (jObj.containsKey("gaf013") && jObj.getString("gaf013").trim().length() != 0) {
/* 136 */           dto.setGaf013(jObj.getString("gaf013"));
/*     */         } else {
/* 138 */           dto.setGaf013("");
/*     */         } 
/* 140 */         if (jObj.containsKey("gaf014") && jObj.getString("gaf014").trim().length() != 0) {
/* 141 */           dto.setGaf014(jObj.getString("gaf014"));
/*     */         } else {
/* 143 */           dto.setGaf014("");
/*     */         } 
/* 145 */         if (jObj.containsKey("gaf015") && jObj.getString("gaf015").trim().length() != 0) {
/* 146 */           dto.setGaf015(jObj.getString("gaf015"));
/*     */         } else {
/* 148 */           dto.setGaf015("");
/*     */         } 
/* 150 */         if (jObj.containsKey("gaf016") && jObj.getString("gaf016").trim().length() != 0) {
/* 151 */           dto.setGaf016(jObj.getString("gaf016"));
/*     */         } else {
/* 153 */           error.append("瀹℃牳鐘舵€佷笉鑳戒负绌?");
/* 154 */           dto.setCheck(Boolean.valueOf(false));
/* 155 */           dto.setError(error.toString());
/* 156 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 159 */         if (jObj.containsKey("gaf017") && jObj.getString("gaf017").trim().length() != 0) {
/* 160 */           dto.setGaf017(jObj.getString("gaf017"));
/*     */         } else {
/* 162 */           error.append("鍏ュ簱鐘舵€佷笉鑳戒负绌?");
/* 163 */           dto.setCheck(Boolean.valueOf(false));
/* 164 */           dto.setError(error.toString());
/* 165 */           batchList.add(dto);
/*     */           
/*     */           continue;
/*     */         } 
/* 169 */         if (jObj.containsKey("gaf001") && jObj.getString("gaf001").trim().length() != 0 && jObj.containsKey("gaf002") && 
/* 170 */           jObj.getString("gaf002").trim().length() != 0) {
/* 171 */           Query query = HBUtil.getHBSession().createQuery("from Gb06 where gaf001=:gaf001 and gaf002=:gaf002");
/* 172 */           query.setString("gaf001", jObj.getString("gaf001"));
/* 173 */           query.setString("gaf002", jObj.getString("gaf002"));
/* 174 */           List<Gb06> list1 = query.list();
/* 175 */           if (list1.size() > 0) {
/* 176 */             error.append("璇ュ崟浣嶅悕绉? + jObj.getString("gaf001") + ",浜哄憳缂栫爜" + jObj.getString("gaf002") + "鍦ㄧ郴缁熼噷宸插瓨鍦ㄦ暟鎹?");
/* 177 */             dto.setCheck(Boolean.valueOf(false));
/* 178 */             dto.setError(error.toString());
/* 179 */             batchList.add(dto);
/*     */             
/*     */             continue;
/*     */           } 
/*     */         } 
/* 184 */         batchList.add(dto);
/*     */       } 
/*     */       continue;
/*     */     } 
/* 188 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(WorkerImportDTO dto) throws AppException {
/* 193 */     HBSession sess = HBUtil.getHBSession();
/* 194 */     List<Gb06> list = DateFactory.JsonOne(Gb06.class, dto.getGrid1Data(), null);
/* 195 */     for (int i = 0; i < list.size(); i++)
/* 196 */       sess.save(list.get(i)); 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\codingstandard\bs\WorkerImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
