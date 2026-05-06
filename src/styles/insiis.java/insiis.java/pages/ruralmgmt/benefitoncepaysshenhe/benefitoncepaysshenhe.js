function doSelect(record){
 	document.all.aac001.value=record.aac001;
}
function setgrid1(){
	var sql="select ac01.aac003,a.opseno,ac01.aac001,ac01.eac001,ac01.aae135,d.operatorname,a.aae036,b.seno,";
	sql=sql+" substr(substr(a.DIGEST,instr(a.DIGEST,'支付总额:','1','1')+5,20),0,instr(substr(a.DIGEST,instr(a.DIGEST,'支付总额:','1','1')+5,15),',',1,1)-1)zfje ";
	sql=sql+" from sbds_userlog a, operationaudit b,ac01 ac01,sysuser d where a.opseno = b.opseno and a.functionid = '728316043193bbc86ebb9caf58b791df' ";
	sql=sql+" and b.auflag = '0' and a.aae011=d.username and a.aac001=ac01.aac001";
	if(document.all.kssj.value){
	  sql=sql+" and to_char(a.aae036,'yyyymmdd')>="+document.all.kssj.value.replace(/-/g,'');
	}
	if(document.all.jssj.value){
	  sql=sql+" and to_char(a.aae036,'yyyymmdd')<="+document.all.jssj.value.replace(/-/g,'');
	}
	if(document.all.eab009.value){                                                                                                                                                                                                                                                                                                                                                                                                                                                                     
	  sql=sql+" and exists (select 1 from ac20 ac20,ab01 ab01 where ac20.aae140='14' and ac20.aaz001=ab01.aaz001 and ab01.eab009='"+document.all.eab009.value+"' and ac20.aac001=ac01.aac001)";
	}
	if(document.all.aaz001.value){                                                                                                                                                                                                                                                                                                                                                                                                                                                                     
	  sql=sql+" and exists (select 1 from ac20 ac20,ab01 ab01 where ac20.aae140='14' and ac20.aaz001=ab01.aaz001 and ab01.aaz001='"+document.all.aaz001.value+"' and ac20.aac001=ac01.aac001)";
	}
	if(document.all.jbr.value){
	  sql=sql+" and a.aae011='"+document.all.jbr.value+"'";
	}
	if(document.all.aac001.value){
	  sql=sql+" and ac01.aac001="+document.all.aac001.value;
	}
//	odin.alert(sql);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:sql,sqlType:"SQL"});
}
function save(){

var gridItemStore=Ext.getCmp("grid1").store;
		var saveData=new Array();
		var j=0;
		var rizhi="";

		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){	
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					if(k=="eac001"){		
						rizhi=rizhi+"社保编号："+gridItemStore.data.itemAt(i).data[k]+";";
					}
					if(k=="aac003"){
						rizhi=rizhi+"姓名："+gridItemStore.data.itemAt(i).data[k]+";";
					}
					if(k=="zfje"){
						rizhi=rizhi+"支付金额："+gridItemStore.data.itemAt(i).data[k]+";";
					}
			
				}
				j++;
			}}

		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
   		document.all.grid1Date.value=store;
    	document.all.rizhi.value=rizhi;  	
    	if(saveData==""){
    		alert("请选择要保存的项目");
    		return;
    	}
    	odin.submit(BenefitOnceShenHeForm,doSuccess,null);
} 
function doDbClick(grid,rowIndex,e){
		//alert(window.dialogArguments.top.SysParam.sysdate);
		var ds=grid.store.data;
		var opseno=ds.itemAt(rowIndex).get("opseno");
	//	var oriopseno=ds.itemAt(rowIndex).get("oriopseno");
		//var url="<%=request.getContextPath()%>/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		//window.showModalDialog(url,window,"help:no;status:no;dialogWidth:500;dialogHeight:200");
		//location.href=url;
		showOriOpLog(opseno);
	}
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
function doSuccess(){
alert("保存成功");
odin.reset();
}

