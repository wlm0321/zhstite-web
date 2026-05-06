/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.danweiqingsuan;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.entity.Printlog;
/*     */ import com.insigma.odin.framework.sys.entity.PrintlogKey;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.GG22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.module.oldagemgmt.danweiqingsuan.DanWeiFanHui;
/*     */ import com.insigma.siis.local.module.oldagemgmt.danweiqingsuan.DanWeiQingSuanForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class DanWeiQingSuanWork
/*     */ {
/*     */   private DanWeiQingSuanForm dto;
/*     */   
/*     */   public DanWeiQingSuanForm getDto() {
/*  37 */     return this.dto;
/*     */   }
/*     */   public void setDto(DanWeiQingSuanForm dto) {
/*  40 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addBillPrint(String repid, String queryName, String param, boolean preview, int ordnum) throws AppException {
/*  45 */     HBSession hbsess = HBUtil.getHBSession();
/*  46 */     Long opseno = new Long(OpLogManager.getOpseno());
/*  47 */     Printlog pl = new Printlog();
/*  48 */     PrintlogKey key = new PrintlogKey();
/*  49 */     key.setOpseno(opseno);
/*  50 */     key.setRepid(repid);
/*  51 */     pl.setId(key);
/*  52 */     pl.setQueryname(queryName);
/*  53 */     pl.setParam(param);
/*  54 */     pl.setPreview(preview ? "1" : "0");
/*  55 */     pl.setOrdnum(new Integer(ordnum));
/*  56 */     hbsess.save(pl);
/*     */   }
/*     */   public DanWeiFanHui save(DanWeiFanHui fh) throws AppException {
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     List<Ab01> li_ab01 = sess.createQuery("from Ab01 where aaz001=" + this.dto.getAaz001()).list();
/*  61 */     if (li_ab01.size() == 1) {
/*  62 */       this.dto.setAab019(((Ab01)li_ab01.get(0)).getAab019());
/*  63 */       this.dto.setAab020(((Ab01)li_ab01.get(0)).getAab020());
/*     */     } else {
/*  65 */       throw new AppException("鏈壘鍒拌鍗曚綅");
/*     */     } 
/*  67 */     GG22 gg22 = new GG22();
/*  68 */     CopyIgnoreProperty.copy(this.dto, gg22);
/*  69 */     sess.save(gg22);
/*  70 */     if (Double.parseDouble(this.dto.getYjzfce()) < 0.0D) {
/*  71 */       zhenjiao();
/*  72 */       fh.setZhengjiao((String)this.dto.getAaz002());
/*  73 */       addBillPrint("JX02011004", "", " aaz002 " + this.dto.getAaz002(), true, 1);
/*     */     } 
/*  75 */     if (Double.parseDouble(this.dto.getYjzfce()) > 0.0D) {
/*  76 */       zhifu();
/*  77 */       fh.setZhifu((String)this.dto.getAaz002());
/*  78 */       addBillPrint("JX02011002", "", " aaz002 " + this.dto.getAaz002(), true, 1);
/*     */     } 
/*  80 */     return fh;
/*     */   }
/*     */   public void zhenjiao() throws AppException {
/*  83 */     HBSession sess = HBUtil.getHBSession();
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
/* 110 */     List<Ab03> li_ab03 = sess.createQuery("from Ab03 as ab03 where ab03.aaz312='JGDWQS' and ab03.aaz001=" + this.dto.getAaz001()).list();
/*     */     
/* 112 */     if (li_ab03.size() > 0 && ((Ab03)li_ab03.get(0)).getAaz313().equals("3")) {
/* 113 */       ((Ab03)li_ab03.get(0)).setAaz313("3");
/* 114 */       sess.update(li_ab03.get(0));
/*     */     } 
/* 116 */     if (li_ab03.size() == 0) {
/* 117 */       Ab03 ab03 = new Ab03();
/* 118 */       ab03.setAaz001(this.dto.getAaz001());
/* 119 */       ab03.setAaz312("JGDWQS");
/* 120 */       ab03.setAaz313("3");
/* 121 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_eab017"))));
/* 122 */       sess.save(ab03);
/*     */     } 
/* 124 */     if (li_ab03.size() > 0 && ((Ab03)li_ab03.get(0)).getAaz313().equals("3")) {
/* 125 */       throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囨敮浠?);
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void zhifu() throws AppException {
/* 131 */     HBSession sess = HBUtil.getHBSession();
/* 132 */     FinancePayDTO fp = new FinancePayDTO();
/* 133 */     fp.setAaa121("A21014");
/* 134 */     fp.setAaz002(this.dto.getAaz002());
/* 135 */     fp.setAae002(this.dto.getAae002());
/* 136 */     fp.setAae145("11");
/* 137 */     fp.setEad031(Double.valueOf(Double.parseDouble(this.dto.getYjzfce())));
/* 138 */     fp.setAaz001(this.dto.getAaz001());
/*     */     
/* 140 */     fp.setAac001(Long.valueOf(0L));
/* 141 */     fp.setAae008(this.dto.getAae008());
/* 142 */     fp.setAae009(this.dto.getAae009());
/* 143 */     fp.setAae010(this.dto.getAae010());
/*     */     
/* 145 */     fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 146 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 147 */     fpa.setAaz159(Long.valueOf(0L));
/* 148 */     fpa.setAab001(this.dto.getAab001s());
/* 149 */     fpa.setAab004(this.dto.getAab004s());
/*     */ 
/*     */     
/* 152 */     fpa.setAab019(this.dto.getAab019());
/* 153 */     fpa.setAab020(this.dto.getAab020());
/* 154 */     fpa.setAae133(this.dto.getAae133());
/* 155 */     fpa.setAae136(this.dto.getAae136());
/*     */     
/* 157 */     ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 158 */     FinancePayItemDTO item = new FinancePayItemDTO();
/* 159 */     item.setAaa157("110015");
/* 160 */     item.setEad018(Double.valueOf(Double.parseDouble(this.dto.getYjzfce())));
/* 161 */     fundList.add(item);
/*     */     
/* 163 */     StringBuffer sb = new StringBuffer();
/* 164 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 165 */     sb.append(jsonin.toString());
/* 166 */     sb.append(";");
/* 167 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 168 */     sb.append(jsonarr.toString());
/* 169 */     sb.append(";");
/* 170 */     jsonin = JSONObject.fromObject(fpa);
/* 171 */     sb.append(jsonin.toString());
/*     */     
/* 173 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 174 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 175 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 176 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/* 178 */     Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/*     */     
/* 180 */     List<Ab03> li_ab03 = sess.createQuery("from Ab03 where aaz312='JGDWQS' and aaz001=" + this.dto.getAaz001()).list();
/*     */     
/* 182 */     if (li_ab03.size() > 0 && ((Ab03)li_ab03.get(0)).getAaz313().equals("3")) {
/* 183 */       ((Ab03)li_ab03.get(0)).setAaz313("3");
/* 184 */       sess.update(li_ab03.get(0));
/*     */     } 
/* 186 */     if (li_ab03.size() == 0) {
/* 187 */       Ab03 ab03 = new Ab03();
/* 188 */       ab03.setAaz001(this.dto.getAaz001());
/* 189 */       ab03.setAaz312("JGDWQS");
/* 190 */       ab03.setAaz313("3");
/* 191 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_eab017"))));
/* 192 */       sess.save(ab03);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\danweiqingsuan\DanWeiQingSuanWork.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
