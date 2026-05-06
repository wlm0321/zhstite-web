/*     */ package WEB.com.insigma.siis.local.business.queuemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBTransaction;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.queuemgmt.bs.OperationRealtimeScoutDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OperationRealtimeScoutBS
/*     */   extends BSSupport
/*     */ {
/*     */   public OperationRealtimeScoutDTO getCollectivityOperationInfo() throws AppException {
/*  29 */     String date = null;
/*     */     try {
/*  31 */       date = DateUtil.numDateToStr(DateUtil.sysDateToNum());
/*  32 */     } catch (AppException e) {
/*  33 */       e.printStackTrace();
/*     */     } 
/*  35 */     String sql1 = "select count(1) as yjfwrs from WaitQue where RegDateTime > to_date('" + date + " 08:00:00','yyyy-mm-dd hh24:mi:ss') " + 
/*  36 */       "and RegDateTime < to_date('" + date + " 18:00:00','yyyy-mm-dd hh24:mi:ss') and status='0'";
/*  37 */     List<HashMap> hpLst1 = ArchivesCommonBS.getQueryInfoByManulSQL(sql1);
/*  38 */     OperationRealtimeScoutDTO dto = new OperationRealtimeScoutDTO();
/*  39 */     if (hpLst1.size() > 0) {
/*  40 */       HashMap hp = hpLst1.get(0);
/*  41 */       dto.setYjfwrs(hp.get("yjfwrs").toString());
/*     */     } 
/*  43 */     String sql2 = "select count(1) as zzdhrs from WaitQue where RegDateTime > to_date('" + date + " 08:00:00','yyyy-mm-dd hh24:mi:ss') " + 
/*  44 */       "and RegDateTime < to_date('" + date + " 18:00:00','yyyy-mm-dd hh24:mi:ss') and status='1'";
/*  45 */     List<HashMap> hpLst2 = ArchivesCommonBS.getQueryInfoByManulSQL(sql2);
/*  46 */     if (hpLst1.size() > 0) {
/*  47 */       HashMap hp = hpLst2.get(0);
/*  48 */       dto.setZzdhrs(hp.get("zzdhrs").toString());
/*     */     } 
/*  50 */     dto.setLhzrs(Long.valueOf(dto.getYjfwrs()).longValue() + Long.valueOf(dto.getZzdhrs()).longValue());
/*  51 */     String sql3 = "select  nvl(ceil(sum(ceil((curedatetime-regdatetime)*24*60))/nvl(max(rownum),1)),0) pjdhsj,nvl(min(ceil((curedatetime-regdatetime)*24*60)),0) dhzssj,nvl(max(ceil((curedatetime-regdatetime)*24*60)),0) dhzcsj from waitque where RegDateTime > to_date('" + 
/*  52 */       date + " 08:00:00','yyyy-mm-dd hh24:mi:ss') " + 
/*  53 */       "and RegDateTime < to_date('" + date + " 18:00:00','yyyy-mm-dd hh24:mi:ss')";
/*  54 */     List<HashMap> hpLst3 = ArchivesCommonBS.getQueryInfoByManulSQL(sql3);
/*  55 */     if (hpLst1.size() > 0) {
/*  56 */       HashMap hp = hpLst3.get(0);
/*  57 */       dto.setPjdhsj(hp.get("pjdhsj").toString());
/*  58 */       dto.setDhzssj(hp.get("dhzssj").toString());
/*  59 */       dto.setDhzcsj(hp.get("dhzcsj").toString());
/*     */     } 
/*  61 */     String sql4 = "select TO_CHAR((nvl(" + dto.getYjfwrs() + ",0)/decode(" + dto.getLhzrs() + ",'0',1," + dto.getLhzrs() + ")*100),'9999990.99') yjfwrsbl,TO_CHAR((nvl(" + dto.getZzdhrs() + ",0)/decode(" + dto.getLhzrs() + ",'0',1," + dto.getLhzrs() + ")*100),'9999990.99') zzdhrsbl," + 
/*  62 */       "TO_CHAR((nvl(" + dto.getPjdhsj() + ",0)/decode(" + dto.getDhzcsj() + ",'0',1," + dto.getDhzcsj() + ")*100),'9999990.99') pjdhsjbl  from dual";
/*  63 */     List<HashMap> hpLst4 = ArchivesCommonBS.getQueryInfoByManulSQL(sql4);
/*  64 */     if (hpLst4.size() > 0) {
/*  65 */       HashMap hp = hpLst4.get(0);
/*  66 */       dto.setYjfwrsbl(String.valueOf(hp.get("yjfwrsbl").toString()) + "%");
/*  67 */       dto.setZzdhrsbl(String.valueOf(hp.get("zzdhrsbl").toString()) + "%");
/*  68 */       dto.setPjdhsjbl(String.valueOf(hp.get("pjdhsjbl").toString()) + "%");
/*     */     } 
/*  70 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OperationRealtimeScoutDTO> getGroupRealtimeScoutInto(String groupset) throws AppException {
/*  81 */     String date = null;
/*     */     try {
/*  83 */       date = DateUtil.numDateToStr(DateUtil.sysDateToNum());
/*  84 */     } catch (AppException e) {
/*  85 */       e.printStackTrace();
/*     */     } 
/*  87 */     String sql = "select a.curegroupno,b.groupname,(select count(1) from waitque b where b.curegroupno=a.curegroupno and b.status='0') dlyjfwbs,(select count(1) from waitque b where b.curegroupno=a.curegroupno and b.status='1') dlxzdhgksl,nvl(ceil(sum(ceil((a.curedatetime-a.regdatetime)*24*60))/(select count(1) from waitque b where b.curegroupno=a.curegroupno and b.status='0')),0) dlgkpjdhsj from waitque a,groupset b  where a.curegroupno=b.groupno and RegDateTime > to_date('" + 
/*     */ 
/*     */       
/*  90 */       date + " 08:00:00','yyyy-mm-dd hh24:mi:ss') " + 
/*  91 */       "and RegDateTime < to_date('" + date + " 18:00:00','yyyy-mm-dd hh24:mi:ss') ";
/*  92 */     if ("0".equalsIgnoreCase(groupset)) {
/*  93 */       sql = String.valueOf(sql) + " and b.groupno in (1,2,3,4,5,6)";
/*     */     } else {
/*  95 */       sql = String.valueOf(sql) + " and b.groupno in (30,31,32,34,35,36,37)";
/*     */     } 
/*  97 */     sql = String.valueOf(sql) + " group by a.curegroupno,b.groupname";
/*  98 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  99 */     List<OperationRealtimeScoutDTO> dtoLst = new ArrayList<OperationRealtimeScoutDTO>();
/* 100 */     int dlyjfwzbs = 0;
/* 101 */     int dlxzdhgkzrs = 0;
/* 102 */     double dldhzsj = 0.0D;
/* 103 */     for (int i = 0; i < hpLst.size(); i++) {
/* 104 */       HashMap hp = hpLst.get(i);
/* 105 */       OperationRealtimeScoutDTO operationRealtimeScoutDTO = new OperationRealtimeScoutDTO();
/* 106 */       CopyIgnoreProperty.copyHashMap(hp, operationRealtimeScoutDTO);
/* 107 */       dtoLst.add(operationRealtimeScoutDTO);
/* 108 */       dlyjfwzbs += Integer.parseInt(operationRealtimeScoutDTO.getDlyjfwbs());
/* 109 */       dlxzdhgkzrs += Integer.parseInt(operationRealtimeScoutDTO.getDlxzdhgksl());
/* 110 */       dldhzsj += Double.parseDouble(operationRealtimeScoutDTO.getDlgkpjdhsj());
/*     */     } 
/* 112 */     OperationRealtimeScoutDTO dto = new OperationRealtimeScoutDTO();
/* 113 */     dto.setDlyjfwzbs(dlyjfwzbs);
/* 114 */     dto.setDlxzdhgkzrs(dlxzdhgkzrs);
/* 115 */     if (hpLst.size() > 0) {
/* 116 */       dto.setDldhzsj(Arith.div(dldhzsj, hpLst.size(), 1));
/*     */     } else {
/* 118 */       dto.setDldhzsj(0.0D);
/*     */     } 
/*     */     
/* 121 */     dtoLst.add(dto);
/* 122 */     return dtoLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void changeOperationInfo(String jklx) throws AppException {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     HBTransaction trans = null;
/*     */     try {
/* 135 */       trans = sess.beginTransaction();
/* 136 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 137 */       String sql = "SELECT * FROM OPERATIONHISTORY where aae011='" + aae011 + "'";
/* 138 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 139 */       if (hpLst.size() > 0) {
/* 140 */         String sql2 = "update OPERATIONHISTORY set jklx=" + jklx + ",aae036=sysdate where aae011='" + aae011 + "'";
/* 141 */         HBUtil.executeUpdate(sql2);
/*     */       } else {
/* 143 */         String sql3 = "insert into OPERATIONHISTORY(aae011,jklx,aae036) values('" + aae011 + "','" + jklx + "',sysdate)";
/* 144 */         HBUtil.executeUpdate(sql3);
/*     */       } 
/* 146 */       trans.commit();
/* 147 */     } catch (Exception e) {
/*     */       try {
/* 149 */         trans.rollback();
/* 150 */       } catch (AppException appException) {
/*     */         return;
/*     */       } 
/*     */     } finally {
/*     */       try {
/* 155 */         sess.closeSession();
/* 156 */       } catch (Exception ex) {
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getJklx() throws AppException {
/* 170 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 171 */     String sql = "SELECT jklx FROM OPERATIONHISTORY where aae011='" + aae011 + "'";
/* 172 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 173 */     if (hpLst.size() > 0) {
/* 174 */       HashMap hp = hpLst.get(0);
/* 175 */       return hp.get("jklx").toString();
/*     */     } 
/* 177 */     return "1";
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
/*     */   public List<OperationRealtimeScoutDTO> getUserRealtimeScoutInto() throws AppException {
/* 189 */     String sql = " select a.userid,(select decode(b.userid,null,'鏆傚仠鏈嶅姟','姝ｅ湪鏈嶅姟涓?) from hardwareset b where b.roomno=a.userid) status,nvl((select b.groupname from waitque t,groupset b where t.curegroupno=b.groupno and t.userid=a.userid and  t.curedatetime >= (sysdate - 1/24/90) and t.curedatetime <= (sysdate + 1/24/90) and rownum=1),'鏃?) groupname,nvl((select t.qno from waitque t where  t.curedatetime >= (sysdate - 1/24/360) and t.userid=a.userid and  t.curedatetime <= (sysdate + 1/24/90) and rownum=1),'鏃?) qno,(select count(1) from waitque where userid=a.userid and status='0') czyyjfwbs from userset a  order by to_number(a.userid)";
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 195 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 196 */     List<OperationRealtimeScoutDTO> dtoLst = new ArrayList<OperationRealtimeScoutDTO>();
/* 197 */     for (int i = 0; i < hpLst.size(); i++) {
/* 198 */       HashMap hp = hpLst.get(i);
/* 199 */       OperationRealtimeScoutDTO dto = new OperationRealtimeScoutDTO();
/* 200 */       CopyIgnoreProperty.copyHashMap(hp, dto);
/* 201 */       dtoLst.add(dto);
/*     */     } 
/* 203 */     return dtoLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\queuemgmt\bs\OperationRealtimeScoutBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
