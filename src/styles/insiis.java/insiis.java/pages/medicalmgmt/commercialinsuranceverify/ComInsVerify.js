	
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
		var start1=document.all.aae015_str.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae015_str.value="";
       	}
		var start=document.all.aae015_str.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");  
			document.all.aae015_str.value=sysdate;
		}
		var startDate=document.all.aae015_str.value; 		
	}
	function endDate2(obj){
		var start1=document.all.aae015_end.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae015_end.value="";
       	}
		var startTime=document.all.aae015_str.value;
		var end=document.all.aae015_end.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.aae015_end.value=systime;
		}
		if((end!="")&&(startTime>end)){
			alert("终止时间不能小于开始时间!");
			document.all.aae015_end.value="";
		}
		var endDate=document.all.aae015_end.value;
	}
	
	function query(){
		if(document.all.aae016.value==""){
	  	       alert("审核状态不能为空");
	  	       return false;   
		}
		if(document.all.aae016.value=="1"||document.all.aae016.value=="2"){
			document.all.shtg.disabled=true;
			document.all.shbtg.disabled=true; 
		}else{
	  		document.all.shtg.disabled=false;
	  		document.all.shbtg.disabled=false;
	  	}
		odin.ext.getCmp('grid1').store.removeAll();
		var aac001=document.all.aac001.value;
		var aac003=document.all.aac003.value;
		var aae135=document.all.aae135.value;
		 
		var ake010_str=document.all.ake010_str.value;
		var ake010_end=document.all.ake010_end.value;
		var eac001=document.all.eac001.value;
		
		var aae015_str=document.all.aae015_str.value;
		var aae015_end=document.all.aae015_end.value;
		
		var qemDTO = {};
			qemDTO.aac003=aac003;
			qemDTO.aae135=aae135;
			qemDTO.aac001=aac001;
			qemDTO.eac001=eac001;
	  		qemDTO.aae016=document.all.aae016.value;
	  		qemDTO.ake010_str=document.all.ake010_str.value;
			qemDTO.ake010_end=document.all.ake010_end.value;
	  		qemDTO.aae015_str=document.all.aae015_str.value;
			qemDTO.aae015_end=document.all.aae015_end.value;
  		queryExpMaster(qemDTO,queryExpMasterSuccess,null);
  	}
  	
	function queryExpMasterSuccess(response){
  		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=false;
  			grid1Data[i].data.aaz227=response.data[i].aaz227;
  			grid1Data[i].data.aaz226=response.data[i].aaz226;
  			grid1Data[i].data.opseno=response.data[i].opseno;
  			grid1Data[i].data.aae140=response.data[i].aae140;
  			grid1Data[i].data.eae020=response.data[i].eae020;
  			grid1Data[i].data.aac003=response.data[i].aac003;
  			grid1Data[i].data.eac001=response.data[i].eac001;
  			grid1Data[i].data.aae145=response.data[i].aae145;
  			grid1Data[i].data.aae008=response.data[i].aae008;
  			grid1Data[i].data.aae009=response.data[i].aae009;
  			grid1Data[i].data.aae010=response.data[i].aae010;
  			grid1Data[i].data.eaz050=response.data[i].eaz050;
  			grid1Data[i].data.aac003s=response.data[i].aac003s;
  			grid1Data[i].data.aae135s=response.data[i].aae135s;
  			grid1Data[i].data.aaa170=response.data[i].aaa170;
  			grid1Data[i].data.aae128=response.data[i].aae128;
  			grid1Data[i].data.aae129=response.data[i].aae129;
  			grid1Data[i].data.ake007=response.data[i].ake007;
  			grid1Data[i].data.aae019=response.data[i].aae019;
  			grid1Data[i].data.ake024=response.data[i].ake024;
  			grid1Data[i].data.eke054=response.data[i].eke054;
  			grid1Data[i].data.eke100=response.data[i].eke100;
  			grid1Data[i].data.aka151=response.data[i].aka151;
  			grid1Data[i].data.akb081=response.data[i].akb081;
  			grid1Data[i].data.ake036=response.data[i].ake036;
  			grid1Data[i].data.elc007=response.data[i].elc007;
  			grid1Data[i].data.akb067=response.data[i].akb067;
  			grid1Data[i].data.aae011=response.data[i].aae011;
  			grid1Data[i].data.aae014=response.data[i].aae014;
  			grid1Data[i].data.aae013=response.data[i].aae013;
  		}  	
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	
  	function save(){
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
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  		document.all.biaoji.value="1"; 
			odin.getGridJsonData("grid1");	 
            odin.submit(document.ComInsVerifyForm,doSuccess,null);  
		   } 
		 document.all.shtg.disabled=true;
	}
 
	function doSuccess(){
 		alert("操作成功");
  		document.all.shtg.disabled=false;
  		query();
  	}
  	
  	function update(){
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
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{  	  	     		
			odin.getGridJsonData("grid1");
            odin.submit(document.ComInsVerifyForm,doSuccess1,null);  
		}
		document.all.shbtg.disabled=true;    
	}
	function doSuccess1(){
  		alert("操作成功");
  		document.all.shbtg.disabled=false;
  		query();
  	}
  	
	function getOpsenoInfo(grid, rowIndex, colIndex, event){
		var opseno = grid.store.getAt(rowIndex).get('opseno');
		doOpenMoreInfoTab(opseno);
	}
	
	function doOpenMoreInfoTab(opseno){
		var src=contextPath+"/common/auditAction.do?method=getOriSource&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="businessOldPage";
		var atitle="业务原始界面";
		var tab=tabs.getItem(aid);        
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);  
	}
	
	//审核时间段
  	function startDate1(obj){
		var start1=document.all.aae015_str.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae015_str.value="";
       	}
		var start=document.all.aae015_str.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if(start>sysdate){
			alert("不能大于当前日期!");  
			document.all.aae015_str.value=sysdate;
		}		
	}
	function endDate1(obj){
		var start1=document.all.aae015_end.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae015_end.value="";
       	}
		var startTime=document.all.ake010_str.value;
		var end=document.all.aae015_end.value;
		var newdate=new Date();
		var m=newdate.getMonth()+1;m=(m <10?"0"+m:m);
		var d=newdate.getDate();d=(d <10?"0"+d:d);
		var systime=newdate.getFullYear()+"-"+m+"-"+d;
		if(end>systime){
			alert("不能大于当前日期!");
			document.all.aae015_end.value=systime;
		}
		if((end!="")&&(startTime>end)){
			alert("终止时间不能小于开始时间!");
			document.all.aae015_end.value="";
		}
	}

function exp(){
	var sql="";
	var eac001 = document.all.eac001.value;
	if (eac001 != "") {
		sql = sql + " and c.eac001='" + eac001 + "'";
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
	var aae015_str = document.all.aae015_str.value;
	if (aae015_str != "") {
		//sql = sql + " and to_number(to_char(b.eaz004,'yyyymmdd'))>=" + DateUtil.strDateToNum(qemDTO.getaae015_str()).toString();
		sql = sql + " and to_number(to_char(b.eaz004,'yyyymmdd'))>=" +aae015_str.replace(/-/g,"").trim();
	}
	var aae015_end = document.all.aae015_end.value;
	if (aae015_end != "") {
		//sql = sql + " and to_number(to_char(b.eaz004,'yyyymmdd'))<=" + DateUtil.strDateToNum(qemDTO.getaae015_end()).toString();
		sql = sql + " and to_number(to_char(b.eaz004,'yyyymmdd'))<=" + aae015_end.replace(/-/g,"").trim();
	}
	var aac001 = document.all.aac001.value;
	if (aac001 != "") {
		sql = sql + " and a.aac001=" + aac001;
	}
	var aae016 = document.all.aae016.value;
	if (aae016 != "0"){
		sql += " and b.eaz003 is not null ";
	}	
	if (aae016 == "3"){
				 
	}
	else if (aae016 == "2") {
		sql = sql + " and a.aka077='2' ";
	} else {
		sql = sql + " and a.aka077='0' ";
	}
	
	sql = "select c.eac001 社保号,c.aac003 姓名,c.aae135 身份证号码,j.eac101 受理单上的手机号,k.mobile_no 绑定的手机号 " +
			" from Kd25 a,Kd24 b, Ac01 c ,Operationaudit o,Sbds_Userlog s,Ae02 d,Ae10 e,Kc01 f,Kc55 j,sb_qzsr_card_mobile k" +
		" where a.aac001=c.aac001 and a.aaz001=e.aaz001 and o.opseno=s.opseno and o.seno=d.aaz002 and o.seno=a.aaz002 and a.aaz227=b.aaz227 "
		+ sql + " and b.aae016='" + aae016 + "'";	
	sql = sql + " and b.ekc001 = f.ekc001(+) and k.clbz(+)='1' and c.aae135 = k.cert_no(+)";
	querySQLSim=sql;
      //odin.alert(querySQLSim);
      odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}



