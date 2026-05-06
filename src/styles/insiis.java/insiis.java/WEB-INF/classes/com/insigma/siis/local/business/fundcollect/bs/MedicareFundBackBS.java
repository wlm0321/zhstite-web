/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac39;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad10;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad18;
/*     */ import com.insigma.siis.local.business.finance.entity.Adf2;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.MedicareFundBackDTO;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ public class MedicareFundBackBS extends BSSupport {
/*     */   public Long save(MedicareFundBackDTO dto) throws AppException {
/*  28 */     HBSession session = HBUtil.getHBSession();
/*  29 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  30 */     Long aae002 = (new SysCal()).getOpym();
/*  31 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  32 */     SysCal syscal = new SysCal();
/*  33 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  34 */     eventDto.setAaz002(dto.getAaz002());
/*  35 */     eventDto.setAaz309("AC39");
/*  36 */     Long ead001 = Long.valueOf(HBUtil.getSequence("SQ_EAD001"));
/*  37 */     Long aaz308 = null;
/*  38 */     JSONArray list = JSONArray.fromObject(dto.getAc01Data());
/*  39 */     Long aac001 = null;
/*  40 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/*  42 */       JSONObject jObj = list.getJSONObject(i);
/*  43 */       boolean checked = jObj.getBoolean("check");
/*  44 */       if (checked) {
/*  45 */         aac001 = Long.valueOf(jObj.getLong("aac001"));
/*  46 */         Long aic002 = Long.valueOf(jObj.getLong("aic002"));
/*  47 */         Long aic003 = Long.valueOf(jObj.getLong("aic003"));
/*  48 */         Long aic004 = Long.valueOf(jObj.getLong("aic004"));
/*     */         
/*     */         try {
/*  51 */           aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  52 */         } catch (Exception e) {
/*  53 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */         } 
/*  55 */         Ac39 ac391 = new Ac39();
/*  56 */         ac391.setAaz308(aaz308);
/*  57 */         ac391.setAaa121(dto.getAaa121());
/*  58 */         ac391.setAac001(aac001);
/*  59 */         ac391.setAae002(aae002);
/*  60 */         ac391.setAaz002(dto.getAaz002());
/*     */         
/*  62 */         ac391.setAic162(Long.valueOf(0L));
/*  63 */         ac391.setAic005(Long.valueOf(0L));
/*  64 */         ac391.setAic002(aic002);
/*  65 */         ac391.setAic010(Double.valueOf(0.0D));
/*  66 */         ac391.setAic003(aic003);
/*  67 */         ac391.setAaa122(Double.valueOf(0.0D));
/*  68 */         ac391.setAic011(Double.valueOf(0.0D));
/*  69 */         ac391.setAic004(aic004);
/*  70 */         ac391.setAaa123(Double.valueOf(0.0D));
/*  71 */         ac391.setAic012(Double.valueOf(0.0D));
/*  72 */         ac391.setAic020(Double.valueOf(0.0D));
/*  73 */         ac391.setAae140("20");
/*  74 */         ac391.setEzd001("20");
/*  75 */         ac391.setAae011(aae011);
/*  76 */         ac391.setAae036(HBUtil.getSysdate());
/*  77 */         ac391.setAic013(Double.valueOf(0.0D));
/*  78 */         ac391.setAaz001(dto.getAaz001());
/*     */         
/*  80 */         ac391.setEad001(ead001);
/*  81 */         session.save(ac391);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/*  87 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  88 */     } catch (Exception e) {
/*  89 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  91 */     Ac39 ac39 = new Ac39();
/*  92 */     ac39.setAaz308(aaz308);
/*  93 */     ac39.setAaa121(dto.getAaa121());
/*  94 */     ac39.setAac001(Long.valueOf(0L));
/*  95 */     ac39.setAae002(aae002);
/*  96 */     ac39.setAaz002(dto.getAaz002());
/*     */     
/*  98 */     ac39.setAic162(Long.valueOf(0L));
/*  99 */     ac39.setAic005(Long.valueOf(0L));
/* 100 */     ac39.setAic002(Long.valueOf(0L));
/* 101 */     ac39.setAic010(dto.getAic010());
/* 102 */     ac39.setAic003(Long.valueOf(0L));
/* 103 */     ac39.setAaa122(Double.valueOf(0.0D));
/* 104 */     ac39.setAic011(dto.getAic011());
/* 105 */     ac39.setAic004(Long.valueOf(0L));
/* 106 */     ac39.setAaa123(Double.valueOf(0.0D));
/* 107 */     ac39.setAic012(dto.getAic012());
/* 108 */     ac39.setAic020(Double.valueOf(0.0D));
/* 109 */     ac39.setAae140("20");
/* 110 */     ac39.setEzd001("20");
/* 111 */     ac39.setAae011(aae011);
/* 112 */     ac39.setAae036(HBUtil.getSysdate());
/* 113 */     ac39.setAic013(dto.getAic013());
/* 114 */     ac39.setAaz001(dto.getAaz001());
/* 115 */     ac39.setAae013(dto.getAae013());
/* 116 */     ac39.setEad001(ead001);
/* 117 */     session.save(ac39);
/*     */ 
/*     */     
/* 120 */     Ad10 ad10 = new Ad10();
/* 121 */     ad10.setEad001(ead001);
/* 122 */     ad10.setAae002(syscal.getOpym());
/* 123 */     ad10.setAaz001(dto.getAaz001());
/*     */     
/* 125 */     ad10.setAac001(Long.valueOf(0L));
/*     */     
/* 127 */     ad10.setAae140("20");
/* 128 */     ad10.setAaa121(dto.getAaa121());
/* 129 */     ad10.setAab033("3");
/* 130 */     ad10.setAae020(Double.valueOf(0.0D));
/* 131 */     ad10.setAae022(Double.valueOf(-dto.getSum().doubleValue()));
/* 132 */     ad10.setAae024(Double.valueOf(0.0D));
/* 133 */     ad10.setAae026(Double.valueOf(0.0D));
/* 134 */     ad10.setAae028(Double.valueOf(0.0D));
/* 135 */     ad10.setEad168(Double.valueOf(-dto.getSum().doubleValue()));
/* 136 */     ad10.setEad169(Double.valueOf(0.0D));
/* 137 */     ad10.setEad136("0");
/* 138 */     ad10.setAae011(aae011);
/* 139 */     ad10.setAae036(HBUtil.getSysdate());
/* 140 */     ad10.setAae017("0");
/* 141 */     ad10.setAab084(Double.valueOf(0.0D));
/* 142 */     ad10.setEab024(Double.valueOf(0.0D));
/* 143 */     ad10.setEae054(Double.valueOf(0.0D));
/* 144 */     ad10.setEae055(Double.valueOf(0.0D));
/* 145 */     ad10.setEzd001("20");
/* 146 */     ad10.setEzd401("1");
/* 147 */     session.save(ad10);
/* 148 */     Ad12 ad12 = new Ad12();
/* 149 */     ad12.setEad027(Long.valueOf(HBUtil.getSequence("SQ_EAD027")));
/* 150 */     ad12.setEad001(ead001);
/* 151 */     ad12.setAaa157("2F0001");
/* 152 */     ad12.setEad018(Double.valueOf(-dto.getSum().doubleValue()));
/* 153 */     ad12.setEad130("0");
/* 154 */     ad12.setEad167("0");
/* 155 */     session.save(ad12);
/*     */     
/* 157 */     Ad18 ad18 = new Ad18();
/* 158 */     ad18.setEad132(Long.valueOf(HBUtil.getSequence("SQ_EAD132")));
/* 159 */     ad18.setEad001(ead001);
/* 160 */     ad18.setAaz312("AAB019");
/* 161 */     Ab01 ab01 = bs.checkaaz001(dto.getAaz001());
/* 162 */     ad18.setAaz313(ab01.getAab019());
/* 163 */     session.save(ad18);
/* 164 */     session.flush();
/*     */     
/* 166 */     return ead001;
/*     */   }
/*     */ 
/*     */   
/*     */   public void sendFinance(Long ead001, Long aaz001, String eac073, String aac080, String aac078) throws AppException {
/* 171 */     List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 172 */     FinanceTradeInterfaceDTO financeDTO = new FinanceTradeInterfaceDTO();
/* 173 */     financeDTO.setEad001(ead001);
/* 174 */     financeDTO.setFlag("0");
/* 175 */     list.add(financeDTO);
/* 176 */     FinanceTradeInterface trade = new FinanceTradeInterface();
/* 177 */     Long ezd001 = trade.FinanceCZ615Trade(Long.valueOf(0L), aaz001, list, "090001");
/* 178 */     HBSession sess = HBUtil.getHBSession();
/* 179 */     Adf2 adf2 = (Adf2)sess.load(Adf2.class, ezd001);
/* 180 */     adf2.setEaz106(eac073);
/* 181 */     adf2.setEaz105(aac078);
/* 182 */     adf2.setEaz104(aac080);
/* 183 */     sess.update(adf2);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\MedicareFundBackBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
