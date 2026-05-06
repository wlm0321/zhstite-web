/**
 * 缴费基数的批量导入
 * @author 周兆巍
 *
 */
 var aaz001;
//////////////////////智能获取单位信息/////////////////////////////////
function orgSearch(){
    var rs=OrgIntelligentSearch();
   	getOrgInfo(rs);
}


function query(){}
 //////////////获取单位信息///////////////
	function getOrgInfo(response){
		/*
		var aaz001=response.data.aaz001;
		document.all.aaz001.value=aaz001;
		if(aaz001!=""){
	 		getOrgPerson(aaz001,0,getOrgPersonSuccess,null);
		}*/
			 aaz001=response.data.aaz001;
			var aae140=document.all.aae140.value;
			if(aae140==null||aae140==""){
				alert("请先填写险种");
				odin.reset();
			}			
		document.all.aaz001.value=aaz001;
		if(aaz001!=""){
		   checkOrgPerson(aaz001,aae140,checkOrgPersonSuccess,null)
		}
	}
	
	
	
	function checkOrgPersonSuccess(response){
		if(!response.data){
			  			odin.confirm("该单位当年该险种做过基数申报，是否继续?",check10);
		}
	}
	
	
	function check10(btn){
		if(btn!="ok"){
		  odin.reset();
		}
	}
	
	
	var rs;//根据单位查询人员信息
	function getOrgPersonSuccess(response)
	{
		rs=response;
		if(document.all.port.checked==false){
  			fillgrid();
		}
	}
	//导入单位申报人员
		/*
	function fillgrid()
	{
		var aaz001=document.all.aaz001.value;
		var date=SysParam.sysdate;
		var ym=(parseInt(date.format('Y'))-1).toString()+'12';
		var aae140=document.all.aae140.value;
		var querySQL=null;
		if(aae140!=''&&aae140!=null){
			querySQL="select distinct a.aaz001,a.aac001,b.eac001,b.aac003,a.aae140,b.aae135 from ac43 a,ac01 b" +
					 " where b.aac001=a.aac001 and a.aaz001="+aaz001+" and a.aae140='"+aae140+"' and a.eac002='0' and a.aaa115='1' " +
					 " and a.aae003='"+ym+"' order by a.aae140,b.eac001";
		}
		else{
			querySQL="select distinct a.aaz001,a.aac001,b.eac001,b.aac003,a.aae140,b.aae135 from ac43 a,ac01 b" +
					 " where b.aac001=a.aac001 and a.aaz001="+aaz001+" and a.aae140 in('10','11') and a.eac002='0' and a.aaa115='1' " +
					 " and a.aae003='"+ym+"' order by a.aae140,b.eac001";
		}
		//alert(querySQL);
		odin.loadPageGridWithQueryParams("payimport",{querySQL:querySQL,sqlType:"SQL"}); 
		//odin.loadPageGridWithQueryParams("payimport1",{querySQL:querySQL,sqlType:"SQL"}); 
		 
	}* */
	//导入单位申报人员
	function searchPerInfo()
	{
		var aaz001=document.all.aaz001.value;
		var aae140=document.all.aae140.value;
		if(aaz001==''||aaz001==null){
			alert('请至少输入一个单位');
		}
		else
			if(document.all.port.checked==false){
				getOrgPerson(aaz001,aae140,getOrgPersonSuccess,null);
		}
	}
	function getOrgPersonSuccess(rs)
	{
		var gridStore=Ext.getCmp("payimport").store;
  		var gridData=new  Array(rs.data.length);
		//alert(rs.data.length);
		var aaz001=document.all.aaz001.value;
		if(rs.data.length>0&&rs!=null)
  		{
	  		for(var i=0;i<rs.data.length;i++){
	  			gridData[i]=new Ext.data.Record({});
	  			gridData[i].data.check = false;
	  			gridData[i].data.aaz001 = aaz001;
	  			gridData[i].data.num = rs.data[i].num;
	  			gridData[i].data.aac001 = rs.data[i].aac001;
	  			gridData[i].data.eac001 = rs.data[i].eac001;
	  			gridData[i].data.aac003 = rs.data[i].aac003;
	  			gridData[i].data.aae135 = rs.data[i].aae135;
	  			gridData[i].data.aic020 = '';
	  			gridData[i].data.aac040 = 0;
	  		}
  		}
  		gridStore.removeAll();
  		gridStore.add(gridData);
	}
	////编辑后事件
	function changeSelect(e)
	{
		var data = e.grid.store.data;
		var originalValue = e.originalValue;//变更前的值
        var value = e.value;//变更后的值
        var row = e.row;//变更行
        if(originalValue!=value&&value!=null&&value!='')
        	data.itemAt(row).set('check',true);
        if(value==''||value==null)
        	data.itemAt(row).set('check',false);
	}

	function changeflag()
	{
		var aaz001=document.all.aaz001.value;
		if(aaz001==''||aaz001==null)
		{
			alert('请先选择单位');
   			document.all.port.checked=true;
			return false;
		}
		if(document.all.port.checked==false)
			searchPerInfo();
		else
			excuteExcel();
	}
	
	//////////人员搜索成功后
	function getPerInfo(response){
		var aac001=response.aac001;
		var eac001=response.eac001;
		var aac003=response.aac003;
		var aae135=response.aae135;
		document.all.aac001.value = aac001;
		document.all.eac001.value = eac001;
		document.all.aac003.value = aac003;
		document.all.aae135.value = aae135;
		var aaz001=document.all.aaz001.value;
 		var payimportData=Ext.getCmp("payimport").store.data;
		if(aaz001 == null || aaz001==""){
			alert("请先选择单位");
			return false;
		}
		else{
			if(aac001 == null || aac001==""){
				alert('请输入人员.....');
				return false;
			}
			else{
				var k=0;
				for(var i=0;i<payimportData.length;i++)
				{
					if(payimportData.itemAt(i).get('aac001')==aac001)
					k++;
				}
				if(k>0)
					alert("申报列表已有此人,请重新确认");
				else
					odin.confirm("是否确定在列表中增加此人申报信息?",doother,'提示');
			}
		}
	}
	function doother(btn)
	{
		var aaz001=document.all.aaz001.value;
		var aac001=document.all.aac001.value;
		var eac001=document.all.eac001.value;
		var aac003=document.all.aac003.value;
		var aae135=document.all.aae135.value;
		if(btn=="ok"){
			odin.addGridRowData('payimport',{check:true,aaz001:aaz001,aac001:aac001,eac001:eac001,aac003:aac003,aae135:aae135,aic020:0,aac040:0});  
		}
	}
    /////////////////////减少一行////////////////////////////////////////
    function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    } 
	showResult2 = function(btn){
		if(btn=="ok"){     
    	var grid=Ext.getCmp('payimport').store;
    	var records = odin.ext.getCmp('payimport').getSelectionModel().getSelections();
    	//records[0].get('aae009')//获取所删除记录的某一属性值?
	    var count = records.length;
	    for(var i=0;i<count;i++)
		    grid.remove(records[i]);
		}         
	}  	
      //////////////////桌面清屏/////////////////
	 function clear()
	 {
       	odin.reset();
	 }
     //////////////////////盘片导入//////////////////////////////
     function  excuteExcel()
	 {	 	
	 	document.all.port.checked=true;
	 	var aaz001=document.all.aaz001.value;
     	if(aaz001==null||aaz001==''){
     		alert("请先查询单位！");
     		return false;
     	}
		var gridData=readExcel("7");
 		var payimportStore=Ext.getCmp("payimport").store;
 		var check=new Array();
  		var payimportData=new Array();
        if(gridData!=null){
		  		for(var i=0;i<gridData.length-1;i++){
		  			payimportData[i]=new Ext.data.Record({});
		            payimportData[i].data.check=true;
	                payimportData[i].data.aaz001=aaz001;
	                payimportData[i].data.num=gridData[i+1][0];//序号
	                payimportData[i].data.eac001=gridData[i+1][1];//社保编码
		  			payimportData[i].data.aac003=gridData[i+1][2];//姓名
	                payimportData[i].data.aae135=gridData[i+1][3];//身份证
		  			payimportData[i].data.aic020=gridData[i+1][4];//申报基数
		  			payimportData[i].data.aac040=0;//工资
		  		}
		  		payimportStore.removeAll();
		  		payimportStore.add(payimportData);
	        }
	        checkPersonBatch();
	 }
	 /////校验人员申报信息
	 function checkPersonBatch()
	 {
        odin.getGridJsonData("payimport");
        var payimportData=document.all.payimportData.value;
        var aaz001=document.all.aaz001.value;
        var aae140=document.all.aae140.value;
        checkPersonBatchInsure(aaz001,aae140,payimportData,checkPersonBatchInsureSuccess,null);
	 }
	 ////////////////////////////校验成功///////////////////////
	 function checkPersonBatchInsureSuccess(response){
  		var payimportStore=Ext.getCmp("payimport").store;
  		var payimportData=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			payimportData[i]=new Ext.data.Record({});
  			payimportData[i].data.check=response.data[i].check;
  			payimportData[i].data.num=payimportStore.data.itemAt(i).get('num');//序号  	
  			payimportData[i].data.aaz001=response.data[i].aaz001;
  			payimportData[i].data.aac001=response.data[i].aac001;
  			payimportData[i].data.eac001=response.data[i].eac001;
            payimportData[i].data.aac003=response.data[i].aac003;
            payimportData[i].data.aae135=response.data[i].aae135;
            payimportData[i].data.aae140=response.data[i].aae140;
            payimportData[i].data.aic020=response.data[i].aic020;
            payimportData[i].data.aac040=response.data[i].aac040;       
            payimportData[i].data.error=response.data[i].error; 
  		}  
  		document.all.personcount.value=response.data.length;		
  		payimportStore.removeAll();
  		payimportStore.add(payimportData);     
     }
     
	var fileNameSim = "";
	var sheetNameSim ="";
	var querySQLSim = "";
     ////导出单位人员.只导出上年末单位在职人员
     function excelOrgEmployee()
     {
     	//expExcel("payimport");
     	var aab001=document.all.aab001.value;
     	var aab004=document.all.aab004.value;
     	fileNameSim="("+aab001+",企业养老)";
     	sheetNameSim="("+aab001+",企业养老)";
     	var aaz001=document.all.aaz001.value;
		var date=SysParam.sysdate;
		var ym=(parseInt(date.format('Y'))-1).toString()+'12';
		if(aaz001==241749 && parseInt(date.format('Y'))==2019){
		querySQLSim="select rownum as "+'"序号"'+" , eac001 "+'"社保编码"'+",aac003 "+'"姓名"'+",aae135 "+'"身份证号"'+",'' "+'"申报基数" '+
 			" from ( select  distinct a.aac001,b.eac001,b.aac003,b.aae135 from ac20 a,ac01 b"
		 +" where b.aac001=a.aac001 and a.aaz001=241749 and a.aae140='10' and aac031='1' order by eac001)";
		 odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
		}else if(aaz001!=null&&aaz001!=''){
			querySQLSim="select rownum as "+'"序号"'+" , eac001 "+'"社保编码"'+",aac003 "+'"姓名"'+",aae135 "+'"身份证号"'+",'' "+'"申报基数" '+
					 " from (select  distinct b.eac001,b.aac003,b.aae135 from ac43 a,ac01 b" +
					 " where b.aac001=a.aac001 and a.aaz001="+aaz001+" and a.aae140='10' and a.eac002='0' and a.aaa115='1' " +
					 " and a.aae003='"+ym+"' order by b.eac001 )";
					
				
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else{
 			alert('请先选择单位');
 			return false;
 		}
     }
     ////导出单位人员.只导出上年末单位在职人员
     function excelOrgEmployee1()
     {
     	//expExcel("payimport");
     	var aab001=document.all.aab001.value;
     	var aab004=document.all.aab004.value;
     	fileNameSim="("+aab001+",事业养老)";
     	sheetNameSim="("+aab001+",事业养老)";
     	var aaz001=document.all.aaz001.value;
		var date=SysParam.sysdate;
		var ym=(parseInt(date.format('Y'))-1).toString()+'12';
     	if(aaz001!=null&&aaz001!=''){
			querySQLSim="select rownum as "+'"序号"'+", eac001 "+'"社保编码"'+",aac003 "+'"姓名"'+",aae135 "+'"身份证号"'+",'' "+'"申报基数" '+
					 " from (select  distinct b.eac001,b.aac003,b.aae135 from ac43 a,ac01 b" +
					 " where b.aac001=a.aac001 and a.aaz001="+aaz001+" and a.aae140='11' and a.eac002='0' and a.aaa115='1' " +
					 " and a.aae003='"+ym+"' order by b.eac001)";
					 //alert(querySQLSim)
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else{
 			alert('请先选择单位');
 			return false;
 		}
     }
     function excelOrgEmployee3()
     {
     	//expExcel("payimport");
     	var aab001=document.all.aab001.value;
     	var aab004=document.all.aab004.value;
     	fileNameSim="("+aab001+",失业保险)";
     	sheetNameSim="("+aab001+",失业保险)";
     	var aaz001=document.all.aaz001.value;
		var date=SysParam.sysdate;
		var ym=(parseInt(date.format('Y'))-1).toString()+'12';
     	if(aaz001!=null&&aaz001!=''){
			querySQLSim="select rownum as "+'"序号"'+", eac001 "+'"社保编码"'+",aac003 "+'"姓名"'+",aae135 "+'"身份证号"'+",'' "+'"申报基数" '+
					 " from (select  distinct b.eac001,b.aac003,b.aae135 from ac43 a,ac01 b" +
					 " where b.aac001=a.aac001 and a.aaz001="+aaz001+" and a.aae140='50' and a.eac002='0' and a.aaa115='1' " +
					 " and a.aae003='"+ym+"' order by b.eac001)";
					 //alert(querySQLSim)
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
     	}
     	else{
 			alert('请先选择单位');
 			return false;
 		}
     }
     function save1(){
     	document.all.flag.value=2;
     	save();
     }
	 ///////////////////////保存////////////////////////////       
	 function save(){
	 	odin.msg="正在处理中.....";
	 	if(document.all.mode.value!='3'){
  	    odin.ext.getCmp('payimport').stopEditing(); 
        odin.getGridJsonData("payimport");
        //alert(document.all.aae140.value);
	 	odin.submit(PaymentWageImportJBYLForm,saveSuccess,saveFail);}
	 	if(document.all.mode.value=='3'){
	 	setPayimport2();
  	    odin.ext.getCmp('payimport2').stopEditing(); 
 //       odin.getGridJsonData("payimport2");
        //alert(document.all.aae140.value);
        odin.getGridJsonData("payimport2");
	 	odin.submit(PaymentWageImportJBYLForm,saveSuccess,saveFail);}
	 }
	 function saveSuccess(response){
	 	odin.alert("保存成功",doOther);
	 }
	 function saveFail(response){
	 	odin.showErrorMessage(response);
	 	odin.reset();
	 }
	 function doOther(){
	 	odin.reset();
	 }	 
	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aac001=record.data.aac001;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aac001+");'>"+value+"</a>";
	   }   
	}
	///////////////////打开人员综合查询//////////////////////////////  
	function openWindow(aac001){
	    var tabs=top.main.tabs;
	    var aid="4028c7be16f518780116f51fe87f0006";  	   
	  	var tab=tabs.getItem(aid);
	  	if (tab){tabs.remove(tab);}		
			odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");
	}
	function inprint(){
		var aaz001=document.all.aaz001.value;
		var aab001=document.all.aab001.value;
		var aab004=document.all.aab004.value;
		var aae140=document.all.aae140.value;
		
		var date=SysParam.sysdate;
		var aae001=date.getYear();
		var ym=(parseInt(aae001)-1).toString()+'12';
		if(aaz001!=null&&aaz001!='')
			odin.reportPrint("JX01030001","Q001","aaz001 "+aaz001+" aab001 "+aab001+" aab004 "+aab004+" aae001 "+aae001+" ym "+ym + " aae140 "+aae140);	
		else{
			alert("请先选择单位");
			return false;
		}
	}
function setPayimport1(){
   var sql="select a.aab001,b.aab004,c.aaz001 aaz001f,count(c.aac001) count1 from ab01 a,ae10 b,ac04fb c where c.aaz001 =b.aaz001 and a.aaz001=c.aaz001";
   var flag=document.all.flagg.value;
   if(flag!=null||flag!=''){
   	sql=sql+" and c.falg ='"+ flag+"'";
   }
   sql=sql+" group by c.aaz001,a.aab001,b.aab004";
   odin.loadPageGridWithQueryParams("payimport1",{querySQL:sql,sqlType:"SQL"}); 
   }
function setPayimport2(){

   var sql="select aac001,decode(checked,'0','是','1','否')check2,checked,numed num,aac003,aic020,eac001,aae135,aae140,aaz157,aaz001,aac040,errored error,payimportdata,checkid,falg,numid from ac04fb where 1=1";
   var flag=document.all.flagg.value;
   if(flag!=null||flag!=''){
   	sql=sql+" and falg ='"+ flag+"'";
   }
   var str='';
   var str2='';
   var gridItemStore=Ext.getCmp("payimport1").store;
   for(var i=0;i<gridItemStore.data.length;i++){
   	if(gridItemStore.data.itemAt(i).get('checked1')==true){
   		if(str=='')
   			str=gridItemStore.data.itemAt(i).get('aaz001f');
   		else str=str+","+gridItemStore.data.itemAt(i).get('aaz001f');
   		}
   		str2=str2+'单位编码:'+gridItemStore.data.itemAt(i).get('aab001')+";单位名称:"+gridItemStore.data.itemAt(i).get('aab004')+";人数:"+gridItemStore.data.itemAt(i).get('count1');
  	}
   if(str==''){
   odin.alert("请选择单位");
   odin.reset();
   return;
   }
   document.all.rizhi.value=str2;
   sql=sql+" and aaz001 in("+str+")";
  // odin.alert(sql);
   odin.loadPageGridWithQueryParams("payimport2",{querySQL:sql,sqlType:"SQL"}); 
 //  setcheck2();
   } 
function setcheck2(){   
   //alert("11");
   		var gridItemStore=Ext.getCmp("payimport2").store.data;
   		alert(gridItemStore.length);
   for(var i=0;i<gridItemStore.data.length;i++){
   alert("33");
   alert(gridItemStore.data.itemAt(i).get('checked'));
   	if(gridItemStore.data.itemAt(i).get('checked')=='0'){
   		odin.ext.getCmp('payimport2').store.data.itemAt(i).set('check',true);
   		}
   if(gridItemStore.data.itemAt(i).get('checked')=='1'){
   	odin.ext.getCmp('payimport2').store.data.itemAt(i).set('check',false);
   	}
   }  
	}
	

