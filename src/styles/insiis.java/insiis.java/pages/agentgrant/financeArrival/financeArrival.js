	function setperson(record){
		document.all.aac001.value=record.data.aac001;
	}
	function setcompany(record){
		document.all.aaz001.value=record.data.aaz001;
	}
	
	function getInfo(){
		var sql="select df82.*,ac01.aac003,ac01.eac001,ac01.aae135,ae10.aab004,ab01.aab001 from df82 df82,ac01 ac01,ae10 ae10,ab01 ab01 where df82.aac001=ac01.aac001 and df82.aaz001=ae10.aaz001 and ab01.aaz001=df82.aaz001 ";
		if(document.all.aae117.value=='0'){
		sql=sql+" and ((df82.ead001 is null) or df82.ead001 = 0)  ";
		}
		
		if(document.all.aac001.value!=null&&document.all.aac001.value!=""){
		 sql=sql+" and df82.aac001='"+document.all.eae022_1.value+"'";
		}
		if(document.all.aaz001.value!=null&&document.all.aaz001.value!=""){
		 sql=sql+" and df82.aaz001='"+document.all.eae022_1.value+"'";
		}
		var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
 //   	odin.alert(sql);
    	odin.loadPageGridWithQueryParams('list', params);
	}

 function seleAll(){
	var gridItemStore=Ext.getCmp("list").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list').store.data.itemAt(i).set('isselect',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list').store.data.itemAt(i).set('isselect',true);
			}
			}
}
	function save(){
		odin.submit(FinanceArrivalForm,saveSucc,null);
	}
	function saveSucc(){
		odin.alert("发送成功");
	}

