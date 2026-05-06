/*     */ package WEB.com.insigma.siis.local.module.common.codeparameter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.CodeParameterBS;
/*     */ import com.insigma.siis.local.business.common.bs.CodeParameterDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CodeParameterItemDTO;
/*     */ import com.insigma.siis.local.module.common.codeparameter.CodeParameterFormDTO;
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
/*     */   
/*     */   public List<CodeParameterItemDTO> loadParameterMessage(String aaa100) throws AppException {
/*  40 */     CodeParameterBS codeParameterBS = new CodeParameterBS();
/*  41 */     return codeParameterBS.loadParameterMessage(aaa100);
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
/*     */   public void addParameter(String aaa100, String aaa101) throws AppException {
/*  54 */     CodeParameterDTO dto = new CodeParameterDTO();
/*  55 */     dto.setAaa100(aaa100);
/*  56 */     dto.setAaa101(aaa101);
/*  57 */     dto.setAaa104("1");
/*     */     
/*  59 */     CodeParameterBS codeParameterBS = new CodeParameterBS();
/*  60 */     codeParameterBS.addParameter(dto);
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
/*     */   public void deleteParameter(String aaa100) throws AppException {
/*  73 */     CodeParameterBS codeParameterBS = new CodeParameterBS();
/*  74 */     codeParameterBS.deleteParameter(aaa100);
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
/*     */   public void save(CodeParameterFormDTO codeParameterFormDTO) throws AppException {
/*  87 */     CodeParameterBS codeParameterBS = new CodeParameterBS();
/*     */     
/*  89 */     List<CodeParameterItemDTO> list = new ArrayList<CodeParameterItemDTO>();
/*  90 */     JSONArray jList = JSONArray.fromObject(codeParameterFormDTO.getList2Data());
/*  91 */     for (int i = 0; i < jList.size(); i++) {
/*  92 */       CodeParameterItemDTO dto = new CodeParameterItemDTO();
/*  93 */       JSONObject jObj = jList.getJSONObject(i);
/*  94 */       dto.setAaz093(Long.valueOf(jObj.getLong("aaz093")));
/*  95 */       dto.setAaa100(jObj.getString("aaa100"));
/*  96 */       dto.setAaa102(jObj.getString("aaa102"));
/*  97 */       dto.setAaa103(jObj.getString("aaa103"));
/*  98 */       dto.setAaa105(jObj.getString("aaa105"));
/*  99 */       dto.setAae100(jObj.getString("aae100"));
/* 100 */       dto.setAaa104(jObj.getString("aaa104"));
/* 101 */       dto.setFlag(Long.valueOf(jObj.getLong("flag")));
/* 102 */       list.add(dto);
/*     */     } 
/*     */     
/* 105 */     codeParameterBS.setList(list);
/*     */     
/* 107 */     List<CodeParameterItemDTO> delList = new ArrayList<CodeParameterItemDTO>();
/* 108 */     jList = JSONArray.fromObject(codeParameterFormDTO.getDeleteList());
/* 109 */     for (int j = 0; j < jList.size(); j++) {
/* 110 */       CodeParameterItemDTO dto = new CodeParameterItemDTO();
/* 111 */       JSONObject jObj = jList.getJSONObject(j);
/* 112 */       dto.setAaz093(Long.valueOf(jObj.getLong("aaz093")));
/* 113 */       dto.setAaa100(jObj.getString("aaa100"));
/* 114 */       dto.setAaa102(jObj.getString("aaa102"));
/* 115 */       dto.setAaa103(jObj.getString("aaa103"));
/* 116 */       dto.setAaa105(jObj.getString("aaa105"));
/* 117 */       dto.setAae100(jObj.getString("aae100"));
/* 118 */       dto.setAaa104(jObj.getString("aaa104"));
/* 119 */       dto.setFlag(Long.valueOf(jObj.getLong("flag")));
/* 120 */       delList.add(dto);
/*     */     } 
/*     */     
/* 123 */     codeParameterBS.setDelList(delList);
/*     */     
/* 125 */     codeParameterBS.save();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\codeparameter\CodeParameterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
