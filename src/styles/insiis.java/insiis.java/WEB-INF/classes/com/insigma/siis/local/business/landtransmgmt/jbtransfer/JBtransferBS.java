/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.jbtransfer;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.IC56B;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic56;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac28;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic18;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BalanceBillBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.insuredmgmt.jbtransfer.Grid1DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.jbtransfer.JBtransferForm;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ 
/*     */ public class JBtransferBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ic18 ic18;
/*     */   
/*     */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/*  44 */     HBSession sess = HBUtil.getHBSession();
/*  45 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aac001=" + aac001 + " and aae140='" + aae140 + "'").list();
/*  46 */     if (li_ac20.size() == 1) {
/*  47 */       return ((Ac20)li_ac20.get(0)).getAaz159();
/*     */     }
/*  49 */     throw new AppException("鍙備繚鍏崇郴鑾峰彇澶辫触");
/*     */   }
/*     */   public void save(JBtransferForm form, Long aaz002) throws AppException {
/*     */     Long aaz308;
/*  53 */     List<Grid1DTO> grid = DateFactory.JsonOne(Grid1DTO.class, form.getSaveDate(), null);
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  56 */     eventDto.setAaz002(aaz002);
/*  57 */     eventDto.setAaz309("AC28");
/*     */ 
/*     */     
/*     */     try {
/*  61 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  62 */     } catch (Exception e) {
/*  63 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  65 */     Ac28 ac28 = new Ac28();
/*  66 */     ac28.setAaz308(aaz308);
/*  67 */     ac28.setAaz159(form.getAaz159());
/*  68 */     ac28.setAae035(DateUtil.sysDateToNum());
/*  69 */     ac28.setAae160("31");
/*     */     
/*  71 */     Long aaz259 = new Long(HBUtil.getSequence("SQ_AAZ259"));
/*     */     
/*  73 */     Double aae257 = Double.valueOf(0.0D);
/*  74 */     Double aae254 = Double.valueOf(0.0D);
/*  75 */     Double aae260 = Double.valueOf(0.0D);
/*  76 */     Long aae201 = Long.valueOf(0L);
/*     */     
/*  78 */     Double aic102 = Double.valueOf(0.0D);
/*  79 */     for (int i = 0; i < grid.size(); i++) {
/*     */       
/*  81 */       Ic56 ic56 = new Ic56();
/*  82 */       Long eaz097 = new Long(HBUtil.getSequence("SQ_EAZ097"));
/*  83 */       ic56.setEaz097(eaz097);
/*  84 */       ic56.setAaz308(aaz308);
/*  85 */       ic56.setAaz001(form.getAaz001());
/*  86 */       ic56.setAae001(((Grid1DTO)grid.get(i)).getAae001());
/*  87 */       ic56.setEac003(Long.valueOf(12L));
/*  88 */       ic56.setAae041(Long.valueOf(ic56.getAae001().longValue() * 100L + 1L));
/*  89 */       ic56.setAae042(Long.valueOf(ic56.getAae001().longValue() * 100L + 12L));
/*  90 */       ic56.setAae180(((Grid1DTO)grid.get(i)).getAae180());
/*  91 */       ic56.setEac021(((Grid1DTO)grid.get(i)).getGrjf());
/*  92 */       ic56.setEac022(((Grid1DTO)grid.get(i)).getGrjf());
/*  93 */       ic56.setEac023(((Grid1DTO)grid.get(i)).getLx());
/*  94 */       ic56.setEac024(((Grid1DTO)grid.get(i)).getLx());
/*  95 */       ic56.setEac027(Double.valueOf(((Grid1DTO)grid.get(i)).getLx().doubleValue() + ((Grid1DTO)grid.get(i)).getGrjf().doubleValue() + ((Grid1DTO)grid.get(i)).getJtbz().doubleValue() + ((Grid1DTO)grid.get(i)).getZfbt().doubleValue()));
/*  96 */       ic56.setEac028(Double.valueOf(ic56.getEac022().doubleValue() + ic56.getEac024().doubleValue()));
/*  97 */       ic56.setAae079(Long.valueOf(form.getAae080()));
/*  98 */       aae201 = Long.valueOf(aae201.longValue() + 12L);
/*  99 */       aic102 = Double.valueOf(aic102.doubleValue() + ic56.getEac027().doubleValue());
/* 100 */       aae257 = Double.valueOf(aae257.doubleValue() + ((Grid1DTO)grid.get(i)).getLx().doubleValue());
/* 101 */       aae254 = Double.valueOf(aae254.doubleValue() + ic56.getEac027().doubleValue());
/* 102 */       IC56B ic56b = new IC56B();
/* 103 */       ic56b.setAaz308(aaz308);
/* 104 */       ic56b.setEaz097(eaz097);
/* 105 */       ic56b.setIca001(((Grid1DTO)grid.get(i)).getJtbz());
/* 106 */       ic56b.setIca002(((Grid1DTO)grid.get(i)).getZfbt());
/* 107 */       sess.save(ic56);
/* 108 */       sess.save(ic56b);
/*     */     } 
/* 110 */     Query query = sess.createQuery("from Ic18 i where i.aac001=:aac001 order by aaz308 desc");
/* 111 */     query.setLong("aac001", form.getAac001().longValue());
/* 112 */     List<Ic18> ic18Lst = query.list();
/* 113 */     if (ic18Lst.size() > 0) {
/* 114 */       Ic18 ic181 = new Ic18();
/* 115 */       ic181 = ic18Lst.get(0);
/* 116 */       ic181.setAaz308(aaz308);
/* 117 */       ic181.setAaz001(form.getAaz001());
/* 118 */       sess.update(ic181);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     Query query = sess.createQuery("from Ic18 i where i.aaz308=:aaz308");
/* 125 */     query.setLong("aaz308", aaz308.longValue());
/* 126 */     List<Ic18> ic18Lst = query.list();
/* 127 */     if (ic18Lst.size() > 0)
/* 128 */       this.ic18 = ic18Lst.get(0); 
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     SysCal sysCal = new SysCal();
/* 134 */     if (this.ic18 != null) {
/* 135 */       List<Ic56> li_ic56 = sess.createQuery("from Ic56 where aaz308=" + this.ic18.getAaz308()).list();
/* 136 */       Long eaz058_1 = new Long(HBUtil.getSequence("SQ_EAZ058"));
/* 137 */       Long eaz058_2 = new Long(HBUtil.getSequence("SQ_EAZ058"));
/* 138 */       Long eaz035 = new Long(HBUtil.getSequence("SQ_EAZ035"));
/* 139 */       Long ead001 = new Long(HBUtil.getSequence("SQ_EAD001"));
/* 140 */       Ab10 ab10 = new Ab10();
/* 141 */       ab10.setEaz058(eaz058_1);
/* 142 */       ab10.setEaz035(eaz035);
/* 143 */       ab10.setAae002(sysCal.getOpym());
/* 144 */       ab10.setAaa121("A20130");
/* 145 */       ab10.setAab033("3");
/* 146 */       ab10.setAac001(this.ic18.getAac001());
/* 147 */       ab10.setAaz001(this.ic18.getAaz001());
/* 148 */       ab10.setAae140("12");
/* 149 */       ab10.setAab033("1");
/* 150 */       ab10.setAab119(Long.valueOf(1L));
/* 151 */       ab10.setAae020(Double.valueOf(0.0D));
/* 152 */       ab10.setAae021(Double.valueOf(0.0D));
/* 153 */       ab10.setAab121(Double.valueOf(0.0D));
/* 154 */       Double aae022_1 = Double.valueOf(0.0D);
/* 155 */       Double aae023_1 = Double.valueOf(0.0D);
/* 156 */       Double aab120_1 = Double.valueOf(0.0D);
/* 157 */       Double aae022_2 = Double.valueOf(0.0D);
/* 158 */       Double aae023_2 = Double.valueOf(0.0D);
/* 159 */       Double aab120_2 = Double.valueOf(0.0D);
/* 160 */       for (int i = 0; i < li_ic56.size(); i++) {
/* 161 */         Ac43 ac43 = new Ac43();
/* 162 */         ac43.setAaz223(new Long(HBUtil.getSequence("SQ_AAZ223")));
/* 163 */         ac43.setEaz058(eaz058_1);
/* 164 */         ac43.setEaz035(eaz035);
/* 165 */         ac43.setAae002(sysCal.getOpym());
/* 166 */         ac43.setAae003(Long.valueOf(((Ic56)li_ic56.get(i)).getAae001().longValue() * 100L + 1L));
/* 167 */         ac43.setAaa115("010");
/* 168 */         ac43.setAaa121("A20130");
/* 169 */         ac43.setAab033("3");
/* 170 */         ac43.setAac001(this.ic18.getAac001());
/* 171 */         ac43.setAaz001(this.ic18.getAaz001());
/* 172 */         ac43.setAae140("12");
/* 173 */         ac43.setEac002("0");
/* 174 */         ac43.setEac003(((Ic56)li_ic56.get(i)).getEac003());
/* 175 */         ac43.setAic020(((Ic56)li_ic56.get(i)).getAae180());
/* 176 */         ac43.setAae020(Double.valueOf(0.0D));
/* 177 */         ac43.setAae021(Double.valueOf(0.0D));
/* 178 */         ac43.setAae022(Double.valueOf(0.0D));
/* 179 */         ac43.setAae023(Double.valueOf(0.0D));
/* 180 */         ac43.setAae024(((Ic56)li_ic56.get(i)).getEac021());
/* 181 */         ac43.setAae025(((Ic56)li_ic56.get(i)).getEac022());
/* 182 */         ac43.setAae026(Double.valueOf(0.0D));
/* 183 */         ac43.setAae027(Double.valueOf(0.0D));
/* 184 */         ac43.setAae028(Double.valueOf(0.0D));
/* 185 */         ac43.setAae029(Double.valueOf(0.0D));
/* 186 */         ac43.setAae058(Double.valueOf(ac43.getAae023().doubleValue() + ac43.getAae021().doubleValue()));
/* 187 */         ac43.setAaz157(Long.valueOf(0L));
/* 188 */         ac43.setAaz159(this.ic18.getAaz159());
/* 189 */         ac43.setAaz289(Long.valueOf(1201L));
/* 190 */         ac43.setAae017("0");
/* 191 */         ac43.setAae078("1");
/* 192 */         ac43.setAaz308(this.ic18.getAaz308());
/* 193 */         ac43.setEzd001("00");
/* 194 */         ac43.setAae079(DateFactory.tranDate(((Ic56)li_ic56.get(i)).getAae079()));
/* 195 */         aae022_1 = Double.valueOf(aae022_1.doubleValue() + ac43.getAae022().doubleValue());
/* 196 */         aae023_1 = Double.valueOf(aae023_1.doubleValue() + ac43.getAae023().doubleValue());
/* 197 */         aab120_1 = Double.valueOf(aab120_1.doubleValue() + ac43.getAic020().doubleValue());
/* 198 */         List<IC56B> li = sess.createQuery("from IC56B where aaz308=" + ((Ic56)li_ic56.get(i)).getAaz308() + 
/* 199 */             " and eaz097=" + ((Ic56)li_ic56.get(i)).getEaz097()).list();
/* 200 */         Ac43 ac43f = new Ac43();
/* 201 */         CopyIgnoreProperty.copy(ac43, ac43f);
/* 202 */         ac43f.setEaz058(eaz058_2);
/* 203 */         ac43f.setAaz223(new Long(HBUtil.getSequence("SQ_AAZ223")));
/* 204 */         ac43f.setAae140("17");
/* 205 */         ac43f.setAae022(Double.valueOf(((IC56B)li.get(0)).getIca001().doubleValue() + ((IC56B)li.get(0)).getIca002().doubleValue() + ((Ic56)li_ic56.get(i)).getEac023().doubleValue()));
/* 206 */         ac43f.setAae023(ac43.getAae022());
/* 207 */         aae022_2 = Double.valueOf(aae022_2.doubleValue() + ac43f.getAae022().doubleValue());
/* 208 */         aae023_2 = Double.valueOf(aae023_2.doubleValue() + ac43f.getAae023().doubleValue());
/* 209 */         aab120_2 = Double.valueOf(aab120_2.doubleValue() + ac43f.getAic020().doubleValue());
/* 210 */         List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='17' and aac001=" + this.ic18.getAac001()).list();
/* 211 */         ac43f.setAaz289(((Ac20)li_ac20.get(0)).getAaz289());
/* 212 */         ac43f.setAaz159(((Ac20)li_ac20.get(0)).getAaz159());
/* 213 */         sess.save(ac43);
/* 214 */         sess.save(ac43f);
/*     */       } 
/* 216 */       ab10.setAae022(Double.valueOf(aae022_1.doubleValue() + aae022_2.doubleValue()));
/* 217 */       ab10.setAae023(Double.valueOf(aae023_1.doubleValue() + aae023_2.doubleValue()));
/* 218 */       ab10.setAab120(aab120_1);
/* 219 */       ab10.setAae024(Double.valueOf(0.0D));
/* 220 */       ab10.setAae025(Double.valueOf(0.0D));
/* 221 */       ab10.setAae026(Double.valueOf(0.0D));
/* 222 */       ab10.setAae027(Double.valueOf(0.0D));
/* 223 */       ab10.setAae028(Double.valueOf(0.0D));
/* 224 */       ab10.setAae029(Double.valueOf(0.0D));
/* 225 */       ab10.setAae017("0");
/* 226 */       ab10.setAae078("1");
/* 227 */       ab10.setAae079(Long.valueOf(DateFactory.DateTranLong8(new Date()).longValue() / 100L));
/* 228 */       ab10.setEad001(ead001);
/* 229 */       ab10.setEaa035("2");
/* 230 */       ab10.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 231 */       ab10.setAae036(new Date());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 240 */       sess.save(ab10);
/*     */       
/* 242 */       BalanceBillBS bs = new BalanceBillBS();
/* 243 */       bs.atifycollectPeson(eaz035, "2", SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\jbtransfer\JBtransferBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
