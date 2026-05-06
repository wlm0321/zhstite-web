
 var fileNameSim = "大病保险拨付明细（中心报销）记录导出";
	var sheetNameSim ="大病保险拨付明细（中心报销）记录导出";
    var querySQLSim = "";
	var DCML="";
	var DCMX="";    
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

 function onQuery(){
		var sql="";
		var querySQL="";
		
		if(document.all.tjkssj.value==null||document.all.tjkssj.value==''){
			alert("请输入统计开始时间");
		}
		if(document.all.tjjssj.value==null||document.all.tjjssj.value==''){
			alert("请输入统计结束时间");
		}
	sql= "select (case when a.aka077 = '0' then '√' when a.aka077 = '1' then '-' when a.aka077 = '2' then '+' else a.aka077 end) tfbj, "+
   "    substr((case"+
   "      when to_char(b.aae019,'yyyymmdd') > 0 then"+
   "       to_char(b.aae019,'yyyymmdd')"+
   "      when to_char(b.aae015,'yyyymmdd') > 0 then"+
   "       to_char(b.aae015,'yyyymmdd')"+
   "      when b.eaz004 > b.aae036 then"+
   "       to_char(b.eaz004,'yyyymmdd')"+
   "      else"+
   "       to_char(b.aae036,'yyyymmdd')"+
   "    end),1,6) jbyf, "+
    "  '340300022034' sbjgbm,"+
    "  (case when c.akb022 in ('1','2','5') then to_char(c.aaz107) when c.akb022 in ('3','6','7') then '330200002' else '110100002' end) sbddyljgbm,"+
   "   (case when c.akb022 in ('1','2','5') then c.aae044 when c.akb022 in ('3','6','7') then '省内定点' else '省外定点' end) ddyljgmc,"+
   "   (case when c.aka101 = '00' then 11 when c.aka101 = '01' then 21 when c.aka101 = '02' then 22 else 23 end) yljgjsdj,"+
   "   '99' yljgdylb,"+
   "   a.aaz216||a.aae283 mzzylsh,"+
   "   d.eac001 sbbh,"+
   "   d.eac001 ybkh,"+
   "   d.aac003 xm,"+
   "   d.aac004 xb,"+
   "   (case when a.eae020 = '25' then '03' else '01' end) cblx,"+
   "   '0' rylb,"+
   "   '1' zjlx,"+
   "   d.aae135 zjhm,"+
   "   (case when a.aka130 in ('21','23','27','28') then '2' else '1' end) jylx,"+
   "   substr(a.aae030,1,4)||'-'||substr(a.aae030,5,2)||'-'||substr(a.aae030,7,2) ghdjsj,"+
   "   b.akc196 sbjbbm,"+
   "   b.ekc005 sbcyzd,"+
   "   '全科' ksmc,"+
   "   (case when c.akb022 in ('1') then '1' else '2' end) zwlx,"+
   "   '0' mzjzyy,"+
   "   '0' zyyy,"+
   "   substr(a.aae030,1,4)||'-'||substr(a.aae030,5,2)||'-'||substr(a.aae030,7,2) ryrq,"+
   "   substr(a.aae031,1,4)||'-'||substr(a.aae031,5,2)||'-'||substr(a.aae031,7,2) cyrq,"+
   "   substr(a.ake010,1,4)||'-'||substr(a.ake010,5,2)||'-'||substr(a.ake010,7,2) jsrq,"+
   "   substr(a.ake010,1,4)||'-'||substr(a.ake010,5,2)||'-'||substr(a.ake010,7,2) jsjz,"+
   "   (case when c.akb022 in ('1','2','5') then '1' else '2' end) jyms,"+
   "   '000000' djh,"+
   "   '1' ddsx,"+
   "   (case when c.akb022 in ('1') then '1' when c.akb022 in ('2','5') then '2' when c.akb022 in ('3','6','7') then '3' else '4' end) qyfw,"+
   "   '1' pkzfdx,"+
   "   a.akc264 bcyyfyfsje,"+
   "   a.akb081 jbylkbxfy,"+
   "   a.akc264 - a.akb081 zlfy,"+
  "    a.eke020 zwzlje,"+
     " 0 zffy,"+
    "  a.aka151 bcjbylqfxje,"+
    "  a.ake039 jbylzffy,"+
    "  0 dsfbzfy,"+
    "  0 qtbxje,"+
    "  round((a.ake029/0.85 + a.ekc017 + a.ake041 + nvl(a.ake042,0)),2) bcdbkbxfy,"+
    "  a.ake029 + a.eke133 + nvl(a.eke134,0) + nvl(a.eke135,0) bcdbpffy,"+
   "   '0' jslx,"+
   "   '10010001' bdsjzr,"+
   "   0 ypf,"+
   "   0 clf,"+
   "   a.akc264 zlf,"+
  "    0 fwssf,"+
 "     g.eaz073 yh,"+
 "     f.aae009 mc,"+
 "     f.aae010 zh,"+
 "     substr(a.aae031,1,6) yf,"+
 "     nvl(a.eke135,0) hjbdbzf "+
 " from kc25 a, kc29 b, kb01 c, ac01 d,ad11 f,ab52 g "+
 "where a.aaz217 = b.aaz217"+
 "  and a.aaz107 = c.aaz107"+
 "  and a.aac001 = d.aac001"+
 "  and f.aae008 = g.aae008(+)"+
  " and b.ead001 = f.ead001"+
 "  and a.ake029 + nvl(a.eke133,0) + nvl(a.eke134,0) + nvl(a.eke135,0) <> 0 "+
 "  and ((a.aka077 in ('0','2','4') "+
 "  and greatest(nvl(to_char(b.aae019,'yyyymmdd'),0),nvl(to_char(b.aae015,'yyyymmdd'),0),nvl(to_char(b.eaz004,'yyyymmdd'),0)) >= "+ document.all.tjkssj.value.replace(/(-)/g,"")+
 "  and greatest(nvl(to_char(b.aae019,'yyyymmdd'),0),nvl(to_char(b.aae015,'yyyymmdd'),0),nvl(to_char(b.eaz004,'yyyymmdd'),0)) <="+ document.all.tjjssj.value.replace(/(-)/g,"")+
 "  ) or (a.aka077 in ('1','3') and a.ake010 >= "+ document.all.tjkssj.value.replace(/(-)/g,"")+" and a.ake010 <= "+ document.all.tjjssj.value.replace(/(-)/g,"")+
   ")) and not b.ead001 is null "+
   "and  not a.aka030 = '2' "+
   "order by (case when c.akb022 in ('1','2','5') then c.aae044 when c.akb022 in ('3','6','7') then '省内定点' else '省外定点' end),a.ake010"
		
DCMX="" +sql;
		 	  var params = {};
	        params.querySQL = sql + querySQL ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid1', params);
		
	}

	  	function expPersonInfo(){
	fileNameSim = "大病保险拨付明细（中心报销）记录导出";
	sheetNameSim = "大病保险拨付明细（中心报销）记录导出";
	querySQLSim = "select (case when a.aka077 = '0' then '√' when a.aka077 = '1' then '-' when a.aka077 = '2' then '+' else a.aka077 end) 退费标记, "+
 "      substr((case"+
 "        when to_char(b.aae019,'yyyymmdd') > 0 then"+
 "         to_char(b.aae019,'yyyymmdd')"+
 "        when to_char(b.aae015,'yyyymmdd') > 0 then"+
 "         to_char(b.aae015,'yyyymmdd')"+
 "        when b.eaz004 > b.aae036 then"+
 "         to_char(b.eaz004,'yyyymmdd')"+
 "        else"+
 "         to_char(b.aae036,'yyyymmdd')"+
 "      end),1,6) 结报月份, "+
 "     '340300022034' 社保机构编码,"+
 "     (case when c.akb022 in ('1','2','5') then to_char(c.aaz107) when c.akb022 in ('3','6','7') then '330200002' else '110100002' end) 社保定点医疗机构编码,"+
 "     (case when c.akb022 in ('1','2','5') then c.aae044 when c.akb022 in ('3','6','7') then '省内定点' else '省外定点' end) 定点医疗机构名称,"+
 "     (case when c.aka101 = '00' then 11 when c.aka101 = '01' then 21 when c.aka101 = '02' then 22 else 23 end) 医疗机构技术等级,"+
 "     '99' 医疗机构待遇类别,"+
 "     a.aaz216||a.aae283 \"门诊/住院流水号\","+
 "      d.eac001 社保编号,"+
 "     d.eac001 医保卡号,"+
 "     d.aac003 姓名,"+
 "     d.aac004 性别,"+
 "     (case when a.eae020 = '25' then '03' else '01' end) \"参保类型(01:职工;03:居民)\","+
 "     '0' 人员类别,"+
 "     '1' 证件类型,"+
 "     d.aae135 证件号码,"+
 "     (case when a.aka130 in ('21','23','27','28') then '2' else '1' end) \"就医类型(1:门诊;2:住院)\","+
 "     substr(a.aae030,1,4)||'-'||substr(a.aae030,5,2)||'-'||substr(a.aae030,7,2) \"挂号/登记时间\","+
 "     b.akc196 社保疾病编码,"+
 "     b.ekc005 社保出院诊断,"+
 "     '全科' 科室名称,"+
 "     (case when c.akb022 in ('1') then '1' else '2' end) 转外类型,"+
 "     '0' 门诊就诊原因,"+
 "     '0' 住院原因,"+
 "     substr(a.aae030,1,4)||'-'||substr(a.aae030,5,2)||'-'||substr(a.aae030,7,2) 入院日期,"+
 "     substr(a.aae031,1,4)||'-'||substr(a.aae031,5,2)||'-'||substr(a.aae031,7,2) 出院日期,"+
 "     substr(a.ake010,1,4)||'-'||substr(a.ake010,5,2)||'-'||substr(a.ake010,7,2) 结算日期,"+
 "     substr(a.ake010,1,4)||'-'||substr(a.ake010,5,2)||'-'||substr(a.ake010,7,2) 结算基准,"+
  "    (case when c.akb022 in ('1','2','5') then '1' else '2' end) 就医模式,"+
  "    '000000' 单据号,"+
  "    '1' 定点属性,"+
  "    (case when c.akb022 in ('1') then '1' when c.akb022 in ('2','5') then '2' when c.akb022 in ('3','6','7') then '3' else '4' end) 区域范围,"+
  "    '1' 赔款支付对象,"+
  "    a.akc264 本次医疗费用发生金额,"+
  "    a.akb081 基本医疗可报销费用,"+
  "    a.akc264 - a.akb081 自理费用,"+
  "    a.eke020 转外自理金额,"+
  "    0 自费费用,"+
  "    a.aka151 本次基本医疗起付线金额,"+
  "    a.ake039 基本医疗支付费用,"+
  "    0 第三方补助费用,"+
  "    0 其他报销金额,"+
  "    round((a.ake029/0.85 + a.ekc017 + a.ake041 + nvl(a.ake042,0)),2) 本次大病可报销费用, "+
  "    a.ake029 + a.eke133 + nvl(a.eke134,0) + nvl(a.eke135,0) 本次大病赔付费用,"+
  "    '0' 结算类型,"+
  "    '10010001' 保单三级责任,"+
  "    0 药品费,"+
  "    0 材料费,"+
  "    a.akc264 诊疗费,"+
 "     0 服务设施费,"+
 "     g.eaz073 银行,"+
 "     f.aae009 名称,"+
 "     f.aae010 账号,"+
 "     substr(a.aae031,1,6) 出院月份," +
 "     a.ake029 补充支付, nvl(a.eke133,0) 大病支付, nvl(a.eke134,0) 特药大病支付,nvl(a.eke135,0) 罕见病大病支付 "+
 " from kc25 a, kc29 b, kb01 c, ac01 d,ad11 f,ab52 g "+
 " where a.aaz217 = b.aaz217"+
 "  and a.aaz107 = c.aaz107"+
 "  and a.aac001 = d.aac001"+
 "  and f.aae008 = g.aae008(+)"+
  " and b.ead001 = f.ead001"+
 "  and a.ake029 + nvl(a.eke133,0) + nvl(a.eke134,0) + nvl(a.eke135,0) <> 0 "+
 "  and ((a.aka077 in ('0','2','4') "+
 "  and greatest(nvl(to_char(b.aae019,'yyyymmdd'),0),nvl(to_char(b.aae015,'yyyymmdd'),0),nvl(to_char(b.eaz004,'yyyymmdd'),0)) >= "+ document.all.tjkssj.value.replace(/(-)/g,"")+
 "  and greatest(nvl(to_char(b.aae019,'yyyymmdd'),0),nvl(to_char(b.aae015,'yyyymmdd'),0),nvl(to_char(b.eaz004,'yyyymmdd'),0)) <="+ document.all.tjjssj.value.replace(/(-)/g,"")+
 "  ) or (a.aka077 in ('1','3') and a.ake010 >= "+ document.all.tjkssj.value.replace(/(-)/g,"")+" and a.ake010 <= "+ document.all.tjjssj.value.replace(/(-)/g,"")+
   ")) and not b.ead001 is null "+
   "and  not a.aka030 = '2' "+
   "order by (case when c.akb022 in ('1','2','5') then c.aae044 when c.akb022 in ('3','6','7') then '省内定点' else '省外定点' end),a.ake010"
		;
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}	
	

