var fileNameSim = "筛查结果导出";
var sheetNameSim ="筛查结果导出";
var querySQLSim = "";

//获取单位信息///////////////
var aaz001=0;
function getOrgInf(response){
	aaz001=response.data.aaz001;
}
function expPersonInfo(){
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
var temp="";
function beforequery(){
	temp="";
	var threemonth=document.all.threemonth.value;
	if(threemonth!=null&&threemonth!=''&&threemonth>0){
		var aae030=document.all.aae030.value;
		var aae031=document.all.aae031.value;
		if ((aae031.substring(0,6)-aae030.substring(0,6))<3){
			alert("开始年月和结束年月小于三个月,请重新输入");
			document.all.aae031.value='';
			return false;
		}
		var kmDTO = {};
			kmDTO.type="1";
			kmDTO.aaz001=aaz001;
			kmDTO.eae020=document.all.eae020.value;
			kmDTO.aae030=document.all.aae030.value;
			kmDTO.aae031=document.all.aae031.value;
			kmDTO.aka130=document.all.aka130.value;
			kmDTO.threemonth=document.all.threemonth.value;
		//生成满足三个月内就诊次数的条件的数据
		createData(kmDTO,successful,null);
	}
	else{
		query();
	}
}
//满足三个月内就诊次数的条件的数据生成成功
function successful(response){
	temp = "select aac001 from Keyperson";
	query();
}
function query(){
	Ext.getCmp("grid1").store.removeAll();
	var qssim="select c.aac003 姓名,c.eac001 人员编码,c.aae135 身份证,sum(a.akc264) 总金额,sum(a.akb081) 医保费用,sum(a.ake038) 个人账户," +
			" sum(a.ake039) 统筹基金,sum(a.ake035+a.ake026) 医疗补助,sum(a.ake032) 二乙基金,sum(a.eke024) 劳模基金,sum(a.ake043) 离休基金," +
			" sum(a.ekb066) 自费基金,sum(a.ekb065) 自负现金,sum(a.akb067) 现金支付,sum(a.elc007) 社保支付,sum(a.ake029) 补充支付 "+
			" from kc25 a,ac01 c";
	var querySQL="select c.aac003,c.eac001,c.aae135,sum(a.akc264) akc264,sum(a.akb081) akb081,sum(a.ake038) ake038,sum(a.ake039) ake039," +
			" sum(a.ake035+a.ake026) ylbz,sum(a.ake032) ake032,sum(a.eke024) eke024,sum(a.ake043) ake043,sum(a.ekb066) ekb066," +
			" sum(a.ekb065) ekb065,sum(a.akb067) akb067,sum(a.elc007) elc007,sum(a.ake029) ake029 "+
			" from kc25 a,ac01 c";
	//通用条件
	var s=" and a.aka077='0' and a.aka030='2' ";
	var aae030=document.all.aae030.value;
	if(aae030!=null&&aae030!=''){
		s += " and a.ake010>="+aae030;
	}
	else{
		alert("请输入开始时间");
		return false;
	}
	var aae031=document.all.aae031.value;
	if(aae031!=null&&aae031!=''){
		s += " and a.ake010<="+aae031;
	}
	else{
		alert("请输入结束时间");
		return false;
	}
	var eae020=document.all.eae020.value;
	if(eae020!=null&&eae020!=''){
		if (eae020=='1'){
		}
		else if(eae020=='22'){
			s += " and a.eae020 in('20','24') and a.akc021<>'31' ";
		}else if(eae020=='33'){
	 		s += " and a.eae020 in('20','24')   ";
		}	
		else if(eae020=='42'){
			s += " and a.eae020 in('20','24','29') and a.akc021<>'31' ";
		}else if(eae020=='43'){
	 		s += " and a.eae020 in('20','24','29')   ";
		}
		else if(eae020!='31'){
	 		s += " and a.eae020='"+eae020+"'";
		}
		else{
	 		s += " and a.akc021 ='31'";	
		}
	} 
	var aka130=document.all.aka130.value;
	if(aka130!=null&&aka130!=''){
		s += " and a.aka130 like '"+aka130+"%' and a.aka130 not in('15','16')";
	}
	s += "";
	if(aaz001!=null&&aaz001!=''){
		s += ' and a.aaz001='+aaz001;
	}
	//一般条件
	var s1="";
	var akc264=document.all.akc264.value;
	if(akc264!=null&&akc264!=''){
		s1 += " and sum(a.akc264)>"+akc264;
	}
	var ake039=document.all.ake039.value;
	if(ake039!=null&&ake039!=''){
		s1 += " and sum(a.ake039)>"+ake039;
	}
	var ylbz=document.all.ylbz.value;
	if(ylbz!=null&&ylbz!=''){
		s1 += " and sum(a.ake035+a.ake026)>"+ylbz;
	}
	var akb067=document.all.akb067.value;
	if(akb067!=null&&akb067!=''){
		s1 += " and sum(a.akb067)>"+akb067;
	}
	var elc007=document.all.elc007.value;
	if(elc007!=null&&elc007!=''){
		s1 += " and sum(a.elc007)>"+elc007;
	}
	var ake029=document.all.ake029.value;
	if(ake029!=null&&ake029!=''){
		s1 += " and sum(a.ake029)>"+ake029;
	}
	var k = 0;
	if(temp==''){
		temp = "select null aac001 from dual ";
	}
	else{
		k += 1;
	}
	var monthtimes=document.all.monthtimes.value;
	if(monthtimes!=null&&monthtimes!=''&&monthtimes>0){
		temp += " union select distinct aac001 " +
			 	" from(select distinct a.aac001,a.aaz107,a.ake010" +
				  	 " from kc25 a where 1=1" +s+")"+
	  		 	" group by aac001,substr(ake010,0,6) " +
	  		 	" having count(aac001)>"+monthtimes;
		k += 1;
	}
	var monthfee=document.all.monthfee.value;
	if(monthfee!=null&&monthfee!=''&&monthfee>0){
		temp += " union select distinct a.aac001 from kc25 a where 1=1" + s +
			 	" group by a.aac001,substr(ake010,0,6) " +
			 	" having sum(a.akb081)>"+monthfee;
		k += 1;
	}
	var yearfee=document.all.yearfee.value;
	if(yearfee!=null&&yearfee!=''&&yearfee>0){
		temp += " union select distinct aac001 from kc25 a where 1=1" + s +
			  	" group by aac001,substr(ake010,0,4) " +
			  	" having sum(a.akb081)>"+yearfee;
		k += 1;
	}
	if(k==0&&s1==''){
		alert("请输入查询条件");
		return false;
	}
	if(k>0){
		querySQL += ",("+temp+") t where a.aac001=c.aac001 and c.aac001=t.aac001 "+s+" group by c.aac003,c.eac001,c.aae135";
		querySQLSim += ",("+temp+") t where a.aac001=c.aac001 and c.aac001=t.aac001 "+s+" group by c.aac003,c.eac001,c.aae135";
	}
	else{
		querySQL += " where a.aac001=c.aac001 "+s+" group by c.aac003,c.eac001,c.aae135";
		qssim += " where a.aac001=c.aac001 "+s+" group by c.aac003,c.eac001,c.aae135";
	}
	if(s1!=''){
		querySQL += " having 1=1 "+s1;
		qssim += " having 1=1 "+s1;
	}
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
	temp="";
}
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	var dto={};
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	var aka063=null;
    var aae283=ds.itemAt(rowIndex).get("aae283");
    if(aae283==null){
    	return false;
    }
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063="+aka063 ,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
}
//////////////对时间格式的控制///////////////////
function doChangeDate(obj){
	var date=obj.value;
	date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
	date = Date.parseDate(date,'Ymd');
	obj.value = date.format('Ymd');
}
function doAae031(obj){
	doChangeDate(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.aae030bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
		return false;
	}
}  

