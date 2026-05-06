
var fileNameSim = "工会互助数据信息列";
var sheetNameSim ="工会互助数据信息列";
var querySQLSim = "";
    
	function startDate(obj){
		var start1=document.all.ake010_str.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.ake010_str.value="";
       	}
		var start=document.all.ake010_str.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");  
			document.all.ake010_str.value=sysdate;
			}
		var startDate=document.all.ake010_str.value; 		
		}
	function endDate(obj){
		var start1=document.all.ake010_end.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.ake010_end.value="";
       	}
		var startTime=document.all.ake010_str.value;
		var end=document.all.ake010_end.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.ake010_end.value=systime;
			}
		if((end!="")&&(startTime>end)){
			alert("结束时间不能小于开始时间!");
			document.all.ake010_end.value="";
			}
		var endDate=document.all.ake010_end.value;
		}

function query(){
	var ake010_str = document.all.ake010_str.value;
	ake010_str = ake010_str.replace(/\s|\-/g, "");//去掉所有空格及"-"
	var ake010_end = document.all.ake010_end.value;
	ake010_end = ake010_end.replace(/\s|\-/g, "");//去掉所有空格及"-"
	var eac001 = document.all.eac001.value;
	var aac003 = document.all.aac003.value;
	var aae135 = document.all.aae135.value;
	var aab301 = document.all.aab301.value;
	var aab004 = document.all.aab004.value;
	
	var sql="";
	if (ake010_str.length>0) {
			sql += " and a.ake010>=" + ake010_str;
	}
	if (ake010_end.length>0) {
		sql += " and a.ake010<=" + ake010_end;
	}
	if (eac001) {
		sql += " and d.eac001='" + eac001 + "'";
	}
	if (aac003) {
		sql += " and b.aac003='" + aac003 + "'";
	}
	if (aae135) {
		sql += " and b.aae135='" + aae135 + "'";
	}
	if (aab301) {
		sql += " and b.aab301='" + aab301 + "'";
	}
	if (aab004) {
		sql += " and b.aab004='" + aab004 + "'";
	}
    
	var querySQL=" Select null Ake010,null Aka130,null Aac003,null Aae135,null aab301,null Aab004,null Aaz107,null Aae044,null Ekc005," +
			 " Sum(a.Akc264) Akc264,Sum(a.Elc007) Elc007, Sum(a.Ekb065) Ekb065,Sum(a.Ekb066) Ekb066,Sum(Nvl(a.Eke050,0)) Eke050" +
        	 " From Kc25 a, Kc84 b, Kc29 c, Ac01 d " +
       		 " Where a.Aac001 = b.Aac001 And a.Aaz271 = b.Aaz308 And a.Aaz217 = c.Aaz217 And b.Aac001 = d.Aac001 " +
         	 " And a.Aka077='0' And nvl(a.Eke050,0) > 0 "+sql+" Union All " +
         	 " Select Ake010,Aka130,Aac003,Aae135,Aab301,Aab004,Aaz107,Aae044,Ekc005,Akc264,Elc007,Ekb065," +
			 " Ekb066,Eke050 from (" +
	         " Select a.ake010,a.aka130,b.Aac003 Aac003,b.Aae135 Aae135,b.Aab301 Aab301,b.Aab004 Aab004,c.Aaz107 Aaz107,c.Aae044 Aae044," +
			 " Nvl(c.Ekc005,c.Ekc004) Ekc005,a.Akc264 Akc264,a.Elc007 Elc007,a.Ekb065 Ekb065,a.Ekb066 Ekb066,Nvl(a.Eke050,0) Eke050" +
        	 " From Kc25 a, Kc84 b, Kc29 c, Ac01 d " +
       		 " Where a.Aac001 = b.Aac001 And a.Aaz271 = b.Aaz308 And a.Aaz217 = c.Aaz217 And b.Aac001 = d.Aac001 " +
         	 " And a.Aka077='0' And nvl(a.Eke050,0) > 0 "+sql+" order by a.akc194 desc) ";
	
	querySQLSim = " Select null 结算日期,null 医疗类别,null 姓名,null 身份证号,null 区,null 工作单位," +
             " Sum(a.Akc264) 总费用,Sum(a.Elc007) 合计报销金额,Sum(Nvl(a.Eke050,0)) 工会互助支付," +
             "  Sum(a.Ekb065) 个人自负现金, Sum(a.Ekb066) 个人自费现金,null 医院编码, null 医院名称, null 疾病名称  " +
        	 " From Kc25 a, Kc84 b, Kc29 c, Ac01 d " +
       		 " Where a.Aac001 = b.Aac001 And a.Aaz271 = b.Aaz308 And a.Aaz217 = c.Aaz217 And b.Aac001 = d.Aac001 " +
         	 " And a.Aka077='0' And nvl(a.Eke050,0) > 0 "+sql+" Union All " +
         	 " Select ake010 结算日期,sbp_public.f_Get_Codeview('AKA130', Aka130) 医疗类别,Aac003 姓名,Aae135 身份证号," +
			 " sbp_public.f_Get_Codeview('AAB301', aab301) 区,Aab004 工作单位,Akc264 总费用,Elc007 合计报销金额," +
             " Eke050 工会互助支付, Ekb065 个人自负现金, Ekb066 个人自费现金,Aaz107 医院编码, Aae044 医院名称, Ekc005 疾病名称 from (" +
	         " Select a.ake010,a.Aka130,b.Aac003,b.Aae135,b.Aab301,b.Aab004,a.Eae020," +
             " c.Aaz107, c.Aae044, Nvl(c.Ekc005, c.Ekc004) Ekc005,a.Akc264,a.Elc007," +
             " Nvl(a.Eke050,0) Eke050, a.Ekb065, a.Ekb066 " +
        	 " From Kc25 a, Kc84 b, Kc29 c, Ac01 d " +
       		 " Where a.Aac001 = b.Aac001 And a.Aaz271 = b.Aaz308 And a.Aaz217 = c.Aaz217 And b.Aac001 = d.Aac001 " +
         	 " And a.Aka077='0' And nvl(a.Eke050,0) > 0 "+sql+" order by a.akc194 desc) ";
	
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

 }
 
 function expExcelData(){
 	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
 }
 


