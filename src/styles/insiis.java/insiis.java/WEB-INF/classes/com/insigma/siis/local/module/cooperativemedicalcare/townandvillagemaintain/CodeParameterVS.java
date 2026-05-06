/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.townandvillagemaintain;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CodeParameterBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CodeParameterDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.CodeParameterItemDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.townandvillagemaintain.CodeParameterFormDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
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
/*     */ public class CodeParameterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<CodeParameterDTO> loadBasicMessage() throws AppException {
/*  27 */     CodeParameterBS codeParameterBS = new CodeParameterBS();
/*  28 */     return codeParameterBS.loadBasicMessage();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CodeParameterItemDTO> loadParameterMessage(String aaa100, String aaa102) throws AppException {
/*  39 */     CodeParameterBS codeParameterBS = new CodeParameterBS();
/*  40 */     return codeParameterBS.loadParameterMessage(aaa100, aaa102);
/*     */   }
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
/*     */   public void save(CodeParameterFormDTO codeParameterFormDTO) throws AppException {
/*  85 */     CodeParameterBS codeParameterBS = new CodeParameterBS();
/*     */     
/*  87 */     List<CodeParameterItemDTO> list = new ArrayList<CodeParameterItemDTO>();
/*  88 */     JSONArray jList = JSONArray.fromObject(codeParameterFormDTO.getList2Data());
/*  89 */     for (int i = 0; i < jList.size(); i++) {
/*  90 */       CodeParameterItemDTO dto = new CodeParameterItemDTO();
/*  91 */       JSONObject jObj = jList.getJSONObject(i);
/*  92 */       dto.setAaz093(Long.valueOf(jObj.getLong("aaz093")));
/*  93 */       dto.setAaa100(jObj.getString("aaa100"));
/*  94 */       dto.setAaa102(jObj.getString("aaa102"));
/*  95 */       dto.setAaa103(jObj.getString("aaa103"));
/*  96 */       dto.setAaa105(jObj.getString("aaa105"));
/*  97 */       dto.setAae100(jObj.getString("aae100"));
/*  98 */       dto.setAaa104(jObj.getString("aaa104"));
/*  99 */       dto.setFlag(Long.valueOf(jObj.getLong("flag")));
/* 100 */       list.add(dto);
/*     */     } 
/*     */     
/* 103 */     codeParameterBS.setList(list);
/*     */     
/* 105 */     List<CodeParameterItemDTO> list2 = new ArrayList<CodeParameterItemDTO>();
/* 106 */     JSONArray jList2 = JSONArray.fromObject(codeParameterFormDTO.getList3Data());
/* 107 */     for (int j = 0; j < jList2.size(); j++) {
/* 108 */       CodeParameterItemDTO dto = new CodeParameterItemDTO();
/* 109 */       JSONObject jObj = jList2.getJSONObject(j);
/* 110 */       dto.setAaz093(Long.valueOf(jObj.getLong("aaz093")));
/* 111 */       dto.setAaa100(jObj.getString("aaa100"));
/* 112 */       dto.setAaa102(jObj.getString("aaa102"));
/* 113 */       dto.setAaa103(jObj.getString("aaa103"));
/* 114 */       dto.setAaa105(jObj.getString("aaa105"));
/* 115 */       dto.setAae100(jObj.getString("aae100"));
/* 116 */       dto.setAaa104(jObj.getString("aaa104"));
/* 117 */       dto.setFlag(Long.valueOf(jObj.getLong("flag")));
/* 118 */       list2.add(dto);
/*     */     } 
/*     */     
/* 121 */     codeParameterBS.setList2(list2);
/*     */     
/* 123 */     List<CodeParameterItemDTO> delList = new ArrayList<CodeParameterItemDTO>();
/* 124 */     jList = JSONArray.fromObject(codeParameterFormDTO.getDeleteList());
/* 125 */     for (int k = 0; k < jList.size(); k++) {
/* 126 */       CodeParameterItemDTO dto = new CodeParameterItemDTO();
/* 127 */       JSONObject jObj = jList.getJSONObject(k);
/* 128 */       dto.setAaz093(Long.valueOf(jObj.getLong("aaz093")));
/* 129 */       dto.setAaa100(jObj.getString("aaa100"));
/* 130 */       dto.setAaa102(jObj.getString("aaa102"));
/* 131 */       dto.setAaa103(jObj.getString("aaa103"));
/* 132 */       dto.setAaa105(jObj.getString("aaa105"));
/* 133 */       dto.setAae100(jObj.getString("aae100"));
/* 134 */       dto.setAaa104(jObj.getString("aaa104"));
/* 135 */       dto.setFlag(Long.valueOf(jObj.getLong("flag")));
/* 136 */       delList.add(dto);
/*     */     } 
/*     */     
/* 139 */     codeParameterBS.setDelList(delList);
/*     */     
/* 141 */     codeParameterBS.save();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\townandvillagemaintain\CodeParameterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
