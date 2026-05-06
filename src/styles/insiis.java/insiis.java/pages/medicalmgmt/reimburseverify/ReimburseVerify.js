	
	function checkRetrieAdminAudit(response){	
    	var aac001;
    	aac001=response.aac001;
    	document.all.aac001.value=aac001;
    }
	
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
			alert("终止时间不能小于开始时间!");
			document.all.ake010_end.value="";
		}
		var endDate=document.all.ake010_end.value;
	}
	
	function startDate2(obj){
		var start1=document.all.eaz004_str.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.eaz004_str.value="";
       	}
		var start=document.all.eaz004_str.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");  
			document.all.eaz004_str.value=sysdate;
		}
		var startDate=document.all.eaz004_str.value; 		
	}
	function endDate2(obj){
		var start1=document.all.eaz004_end.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.eaz004_end.value="";
       	}
		var startTime=document.all.eaz004_str.value;
		var end=document.all.eaz004_end.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.eaz004_end.value=systime;
		}
		if((end!="")&&(startTime>end)){
			alert("终止时间不能小于开始时间!");
			document.all.eaz004_end.value="";
		}
		var endDate=document.all.eaz004_end.value;
	}
	
	function query(){
//		alert("11111111111111111");
		if(document.all.eaz002.value==""){
	  	       alert("审核状态不能为空");
	  	       return false;   
		}
		if(document.all.eaz002.value=="1"||document.all.eaz002.value=="2"){
			document.all.shtg.disabled=true;
			document.all.shbtg.disabled=true; 
		}else{
	  		document.all.shtg.disabled=false;
	  		document.all.shbtg.disabled=false;
	  	}
		odin.ext.getCmp('grid1').store.removeAll();
		var aac001=document.all.aac001.value;
		var aka130=document.all.aka130.value;
		var aac003=document.all.aac003.value;
		var aae135=document.all.aae135.value;
		 
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var eac001=document.all.eac001.value;
		
		var eaz004_str=document.all.eaz004_str.value;
		var eaz004_end=document.all.eaz004_end.value;
		
		var qemDTO = {};
			qemDTO.aac003=aac003;
			qemDTO.aae135=aae135;
			qemDTO.aac001=aac001;
			qemDTO.eac001=eac001;
	  		qemDTO.aka130=aka130;
	  		qemDTO.flag=MDParam.param1;
	  		qemDTO.eaz002=document.all.eaz002.value;
	  		qemDTO.ake010_str=document.all.ake010_str.value;
			qemDTO.ake010_end=document.all.ake010_end.value;
			qemDTO.eaz003=document.all.eaz003.value;
	  		qemDTO.eaz004_str=document.all.eaz004_str.value;
			qemDTO.eaz004_end=document.all.eaz004_end.value;
			qemDTO.aae011id=document.all.aae011id.value;
			qemDTO.eaz003id=document.all.eaz003id.value;
  		queryExpMaster(qemDTO,queryExpMasterSuccess,null);
  	}
  	
	function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.aka130=response.data[i].aka130;
  			grid1Data[i].data.aaz216=response.data[i].aaz216;
  			grid1Data[i].data.aaz218=response.data[i].aaz218;
  			grid1Data[i].data.aaz217=response.data[i].aaz217;
  			grid1Data[i].data.ekc005=response.data[i].ekc005;	
  			grid1Data[i].data.aab004=response.data[i].aab004;	
  			aae030 =response.data[i].aae030;
  			aae031 =response.data[i].aae031;
			var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
			var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
			var akc021=null;
			var eke020=null;
  			grid1Data[i].data.aae030=a;
  			grid1Data[i].data.aae031=b;
  			if(typeof(response.data[i].eke134)=='undefined'){
  				response.data[i].eke134=0;
  			}
  			if(typeof(response.data[i].eke133)=='undefined'){
  				response.data[i].eke133=0;
  			}
  			if(typeof(response.data[i].ake029)=='undefined'){
  				response.data[i].ake029=0;
  			}
  			if(typeof(response.data[i].eke048)=='undefined'){
  				response.data[i].eke048=0;
  			}
  			if(typeof(response.data[i].eke045)=='undefined'){
  				response.data[i].eke045=0;
  			}
  			if(typeof(response.data[i].eke046)=='undefined'){
  				response.data[i].eke046=0;
  			}
  			
  			grid1Data[i].data.akc021=response.data[i].akc021;
  			akc021=response.data[i].akc021;
  			grid1Data[i].data.aaz216=response.data[i].aaz216;
  			grid1Data[i].data.akb081=response.data[i].akb081; 		
  			grid1Data[i].data.aae044=response.data[i].aae044; 			
  			grid1Data[i].data.akc228=response.data[i].akc228;
  			grid1Data[i].data.ake051=response.data[i].ake051;
  			grid1Data[i].data.eke060=response.data[i].eke060;
  			grid1Data[i].data.elc007=response.data[i].elc007;
  			grid1Data[i].data.opseno=response.data[i].opseno;
  			grid1Data[i].data.aae283=response.data[i].aae283;
  		//嘉兴加	
  			grid1Data[i].data.akc264=response.data[i].akc264;
  			grid1Data[i].data.akc253=response.data[i].akc253;
  			//alert(response.data[i].eae020);
  			grid1Data[i].data.eae020=response.data[i].eae020;
  			eke020=response.data[i].eae020;
//  			alert(eke020 +"::" + response.data[i].eke133);
  			if(eke020=='25'){
  				grid1Data[i].data.eke133=accAdd(response.data[i].ake029,response.data[i].eke133);
  				grid1Data[i].data.eke134=response.data[i].eke134;
  			}else{
  				grid1Data[i].data.ake029=response.data[i].ake029;
  				grid1Data[i].data.eke133=response.data[i].eke133;
  				grid1Data[i].data.eke134=response.data[i].eke134;
  			}
  			grid1Data[i].data.dbbx=accAdd(response.data[i].eke133,response.data[i].eke134);
  			grid1Data[i].data.bcdb=accAdd(response.data[i].ake029,accAdd(response.data[i].eke133,response.data[i].eke134));
//  			grid1Data[i].data.ake029=response.data[i].ake029;
  			//alert(response.data[i].akb067);
  			grid1Data[i].data.akb067=response.data[i].akb067;
  			grid1Data[i].data.aae011=response.data[i].aae011;
  			grid1Data[i].data.aae036=response.data[i].aae036;
  			grid1Data[i].data.eaz003=response.data[i].eaz003;
  			grid1Data[i].data.eaz004=response.data[i].eaz004;
  		//	alert(response.data[i].aae014);
  			grid1Data[i].data.aae014=response.data[i].aae014;
  			grid1Data[i].data.aae015=response.data[i].aae015;
  			grid1Data[i].data.aae018=response.data[i].aae018;
  			grid1Data[i].data.eke045=response.data[i].eke045;
  			grid1Data[i].data.eke046=response.data[i].eke046;
  			grid1Data[i].data.eke048=response.data[i].eke048;
//  			grid1Data[i].data.sbzj=response.data[i].elc007-(response.data[i].ake029+response.data[i].eke133);
  			grid1Data[i].data.sbzj=Subtr(response.data[i].elc007,accAdd((accAdd(response.data[i].ake029,response.data[i].eke133)),response.data[i].eke134));
  			grid1Data[i].data.aae008=response.data[i].aae008;
  			grid1Data[i].data.aae009=response.data[i].aae009;
  			grid1Data[i].data.aae010=response.data[i].aae010;
  			grid1Data[i].data.eaz050=response.data[i].eaz050;
  			grid1Data[i].data.eaz004=response.data[i].eaz004;
  			grid1Data[i].data.eaz003=response.data[i].eaz003;
  			grid1Data[i].data.sbzj2=Subtr(response.data[i].elc007,accAdd((accAdd(response.data[i].ake029,response.data[i].eke133)),response.data[i].eke134));
//  			grid1Data[i].data.sbzj2=response.data[i].elc007-(response.data[i].ake029+response.data[i].eke133);
  			grid1Data[i].data.aae145=response.data[i].aae145;
  			grid1Data[i].data.ake010=response.data[i].ake010;
  			grid1Data[i].data.bcdb2=accAdd(response.data[i].ake029,accAdd(response.data[i].eke133,response.data[i].eke134));
  			grid1Data[i].data.hjbx2=response.data[i].elc007;
  			
  		}  	
//  		alert(response.data[0].eaz004);	
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	
  	function save(){
  		if(MDParam.param1=='25' || MDParam.param1=='53'){
			document.all.flag.value="25";
  		}
  		else{
			document.all.flag.value="1";
  		}
  		
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	var k=0;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       k+=1;
	  	    }
	  	}
	  	if(MDParam.param1=='25'&&k>1){
	  		alert("一次只允许审核一笔数据！");
	  		return false;
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  		document.all.biaoji.value="1"; 
			odin.getGridJsonData("grid1");	 
            odin.submit(document.QueryExpMasterForm,doSuccess,null);  
		   } 
		 document.all.shtg.disabled=true;
	}
 
	function doSuccess(){
 		alert("操作成功");
  		document.all.shtg.disabled=false;
  		query();
  	}
  	
  	function update(){
  		if(MDParam.param1=='25'){
			document.all.flag.value="25";
  		}
  		else{
			document.all.flag.value="1";
  		}
  		document.all.biaoji.value="2";
	  	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	var k=0;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       k+=1;
	  	    }
	  	}
	  	if(MDParam.param1=='25'&&k>1){
	  		alert("一次只允许审核一笔数据！");
	  		return false;
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{  	  	     		
			odin.getGridJsonData("grid1");
            odin.submit(document.QueryExpMasterForm,doSuccess1,null);  
		}
		document.all.shbtg.disabled=true;    
	}
	function doSuccess1(){
  		alert("操作成功");
  		document.all.shbtg.disabled=false;
  		query();
  	}
    //////////////////获取业务的操作日志////////////////////////////
	//function getOpsenoInfo(grid,rowIndex,e){
	//	var aka030=grid.store.data.itemAt(rowIndex).get("aka030");
		//if(aka030=='4'){
	 //       var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
	//        showOriOpLog(opseno);
	   // }else{
	    //	var aaz216=grid.store.data.itemAt(rowIndex).get("aaz216");
		//	return "<a href='javascript:showDetail("+aaz216+")'>费用明细</a>";
	   // }
	//}
	function getOpsenoInfo(grid, rowIndex, colIndex, event){
		var opseno = grid.store.getAt(rowIndex).get('opseno');
		doOpenMoreInfoTab(opseno);
	}
    ///////////////////界面还原///////////////////////////
	/*function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}*/
	function doOpenMoreInfoTab(opseno){
		var src=contextPath+"/common/auditAction.do?method=getOriSource&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="businessOldPage";
		var atitle="业务原始界面";
		var tab=tabs.getItem(aid);        
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);  
	}
	
	function opsenToDetail(aaz216,params,record){
	var aaz216=record.data.aaz216;
	return "<a href='javascript:showDetail("+aaz216+")'>费用明细</a>";
	
	}
	
	function showDetail(aaz216){
		var src=contextPath+"/pages/medicalmgmt/reimburseverify/ReimburseDetail.jsp?aaz216="+aaz216;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="报销费用明细";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
	//审核时间段
  	function startDate1(obj){
		var start1=document.all.eaz004_str.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.eaz004_str.value="";
       	}
		var start=document.all.eaz004_str.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");  
			document.all.eaz004_str.value=sysdate;
		}		
	}
	function endDate1(obj){
		var start1=document.all.eaz004_end.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.eaz004_end.value="";
       	}
		var startTime=document.all.ake010_str.value;
		var end=document.all.eaz004_end.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.eaz004_end.value=systime;
		}
		if((end!="")&&(startTime>end)){
			alert("终止时间不能小于开始时间!");
			document.all.eaz004_end.value="";
		}
	}

function exp(){
	var sql="";
	var eac001 = document.all.eac001.value;
	if (eac001 != "") {
		sql = sql + " and c.eac001='" + eac001 + "'";
	}
	var aka130 = document.all.aka130.value;
	if (aka130 != "") {
		sql = sql + " and a.aka130='" + aka130 + "'";
	}
	var aac003 = document.all.aac003.value;
	if (aac003 != "") {
		sql = sql + " and c.aac003='" + aac003 + "'";
	}
	var aae135 = document.all.aae135.value;
	if (aae135 != "") {
		sql = sql + " and c.aae135='" + aae135 + "'";
	}
	var ake010_str = document.all.ake010_str.value;
	if (ake010_str != "") {
		//sql = sql + " and a.ake010>=" + DateUtil.strDateToNum(qemDTO.getAke010_str()).toString();
		sql = sql + " and a.ake010>=" + ake010_str.replace(/-/g,"").trim();
	}
	
	var ake010_end = document.all.ake010_end.value;
	if (ake010_end != "") {
		//sql = sql + " and a.ake010<=" + DateUtil.strDateToNum(qemDTO.getAke010_end()).toString();
		sql = sql + " and a.ake010<=" + ake010_end.replace(/-/g,"").trim();
	}
	var eaz004_str = document.all.eaz004_str.value;
	if (eaz004_str != "") {
		//sql = sql + " and to_number(to_char(b.eaz004,'yyyymmdd'))>=" + DateUtil.strDateToNum(qemDTO.getEaz004_str()).toString();
		sql = sql + " and to_number(to_char(b.eaz004,'yyyymmdd'))>=" +eaz004_str.replace(/-/g,"").trim();
	}
	var eaz004_end = document.all.eaz004_end.value;
	if (eaz004_end != "") {
		//sql = sql + " and to_number(to_char(b.eaz004,'yyyymmdd'))<=" + DateUtil.strDateToNum(qemDTO.getEaz004_end()).toString();
		sql = sql + " and to_number(to_char(b.eaz004,'yyyymmdd'))<=" + eaz004_end.replace(/-/g,"").trim();
	}
	var aac001 = document.all.aac001.value;
	if (aac001 != "") {
		sql = sql + " and a.aac001=" + aac001;
	}
	var aae011id = document.all.aae011id.value;
	if (aae011id != "") {
		sql = sql + " and b.aae011='" + aae011id + "'";
	}
	var eaz003id = document.all.eaz003id.value;
	if (eaz003id != "") {
		sql = sql + " and b.eaz003='" + eaz003id + "'";
	}
	var eaz002 = document.all.eaz002.value;
	if (eaz002 != "0"){
		sql += " and b.eaz003 is not null ";
	}	
	if (eaz002 == "3"){
				 
	}
	else if (eaz002 == "2") {
		sql = sql + " and a.aka077='2' ";
	} else {
		sql = sql + " and a.aka077='0' ";
	}
	var flag = MDParam.param1;
	if (flag == "0") {
		sql = sql + " and  (a.eae020 in('20','24') or (a.aae031>=20110101 and a.eae020='29' )) ";
	}
	if (flag == "1") {
		sql = sql + " and  (a.eae020='29' and a.aae031<=20101231 )";
	}
	if (flag == "2") {
		sql = sql + " and a.eae020='27' ";
	}
	if (flag == "25") {
		sql = sql + " and a.eae020='25' ";
	}
	var eaz003 = document.all.eaz003.value;
	if (eaz003 != "" && eaz003 !=null) {
		sql = sql + " and b.eaz003='" + eaz003 + "'";
	}
	
	var eaz004_str = document.all.eaz004_str.value;
	if (eaz004_str != "" && eaz004_str != null) {
		//sql = sql + " and to_char(b.eaz004,'yyyymmdd')>=" + DateUtil.strDateToNum(qemDTO.getEaz004_str()).toString() ;
		sql = sql + " and to_char(b.eaz004,'yyyymmdd')>=" + eaz004_str.replace(/-/g,"").trim() ;
	}
	var eaz004_end = document.all.eaz004_end.value;
	if (eaz004_end != "" && eaz004_end != null) {
		//sql = sql + " and to_char(b.eaz004,'yyyymmdd')<=" + DateUtil.strDateToNum(qemDTO.getEaz004_end()).toString() ;
		sql = sql + " and to_char(b.eaz004,'yyyymmdd')<=" + eaz004_end.replace(/-/g,"").trim() ;
	}
	sql = "select c.eac001 社保号,c.aac003 姓名,c.aae135 身份证号码,j.eac101 受理单上的手机号,k.mobile_no 绑定的手机号 from Kc25 a,Kc29 b, Ac01 c ,Operationaudit o,Sbds_Userlog s,Ae02 d,Ae10 e,Ywsltokci5 f,YWSL h,Kc54 i,Kc55 j,sb_qzsr_card_mobile k" +
		" where a.aac001=c.aac001 and a.aaz001=e.aaz001 and o.opseno=s.opseno and o.seno=d.aaz002 and o.seno=a.aaz002 and a.aaz217=b.aaz217 "
		+ sql + " and a.aka030='1' and b.eaz002='" + eaz002 + "'";	
	sql = sql + " and a.aaz217 = f.aaz217(+) and f.aae610 = h.aae610(+) and (h.aae100='1' or h.aae100 is null) and h.aac001 = i.aac001(+) and h.eaz050 = i.eaz050(+) and (i.aae100='1' or i.aae100 is null) and (i.aae145 in ('11','51') or i.aae145 is null) and i.aac001 is null and c.aac001 = j.aac001(+) and k.clbz(+)='1' and c.aae135 = k.cert_no(+)";
	querySQLSim=sql;
      //odin.alert(querySQLSim);
      odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

//加法函数，用来得到精确的加法结果 
//说明：javascript的加法结果会有误差，在两个浮点数相加的时候会比较明显。这个函数返回较为精确的加法结果。 
//调用：accAdd(arg1,arg2) 
//返回值：arg1加上arg2的精确结果 
function accAdd(arg1,arg2){ 
var r1,r2,m; 
try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0} 
try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0} 
m=Math.pow(10,Math.max(r1,r2)) 
return (arg1*m+arg2*m)/m 
} 
//给Number类型增加一个add方法，调用起来更加方便。 
Number.prototype.add = function (arg){ 
return accAdd(arg,this); 
}

function Subtr(arg1,arg2){
     var r1,r2,m,n;
     try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0}
     try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0}
     m=Math.pow(10,Math.max(r1,r2));
     //last modify by deeka
     //动态控制精度长度
     n=(r1>=r2)?r1:r2;
     return ((arg1*m-arg2*m)/m).toFixed(n);
}
	

