function clear(){
	odin.reset();
}
function save(){}
function compute(){}
function getPersonInfo(record){
	var aac001=record.aac001;
	document.all.aac003.value=record.aac003;
	document.all.aac001.value=aac001;
	findStopInfo(aac001,findSuccess,findFail);
}
 function findSuccess(response){
 	if(response.data!=null){
 		var ab02Store=Ext.getCmp("stopInfo").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aae140="20";
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aaz308=response.data[i].aaz308;
  			ab02Data[i].data.eac001=response.data[i].eac001;
            ab02Data[i].data.aae135=response.data[i].aae135;
            ab02Data[i].data.aac003=response.data[i].aac003;
			ab02Data[i].data.eac160=response.data[i].eac160;
			ab02Data[i].data.aaz002=response.data[i].aaz002;
			ab02Data[i].data.aae002=response.data[i].aae030;
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
 	}else{
 		alert("没有要审核的医保中断待遇停保");
 		odin.reset();
 	}
}
    
function findFail(response){
    	odin.showErrorMessage(response);
    	odin.reset();
}
function stratchange(){

}
function query(){
	var aac001 =document.all.aac001.value;
/*	var strat =document.all.strat.value;
	var end =document.all.end.value;
	var zdys =document.all.zdys.value;*/
	var sql="select b.aaz308,b.aaz002,b.aac001,'20' aae140,b.eac159,b.eac160,b.ead164,a.eac001,a.aae135,a.aac003,b.aae030 aae002 from ac01 a,ac23 b where b.ead164='0' and a.aac001=b.aac001";
	if(aac001!=null&&aac001!=''&&aac001!="undefined"){
		sql=sql+" and b.aac001="+aac001;
	}
	/*if(strat!=null&&strat!=''&&strat!="undefined"){
		sql=sql+" and b.aae030>="+strat;
	}
	if(end!=null&&end!=''&&end!="undefined"){
		sql=sql+" and b.aae030<="+end;
	}
	if(aac001!=null&&aac001!=''&&aac001!="undefined"){
		sql=sql+" and aac001="+aac001;
	}
	alert(sql);*/
	var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('stopInfo', params);
//	odin.loadPageGridWithQueryParams("stopInfo",{querySQL:sql,sqlType:"SQL"});
//	findStopInfo("",findSuccess,findFail);
}



function saveSuccess(response){
	alert("保存成功");
	odin.reset();
}

function stopSave(){
	
	var ab02Store=Ext.getCmp("stopInfo").store;
	for(var i=0;i<ab02Store.data.length;i++){
		ab02Store.data.itemAt(i).set("eac160","1");
	}
	
	
		var addStore = Ext.getCmp('stopInfo').store;	
		var listData = new Array();  
		var j=0; 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
				listData[j]={};
				listData[j].check=addStore.data.itemAt(i).get('check');		
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aae140=addStore.data.itemAt(i).get('aae140');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].eac160=addStore.data.itemAt(i).get('eac160');
				listData[j].aaz002=addStore.data.itemAt(i).get('aaz002');
				listData[j].aaz308=addStore.data.itemAt(i).get('aaz308');
				j++;
			 }	
		}
		
 		if(j==0){
			odin.alert("请先勾选再点按钮");
    		return;
		}else{
				var addData = Array(j);
			for (var i = 0; i < j; i++) {
				addData[i] = new Ext.data.Record(listData[i]);
			}	
	    	addStore.removeAll();
	  		addStore.add(addData);
		}

  		
	odin.getGridJsonData("stopInfo");
	odin.submit(document.stopSixMonths_wanghForm,saveSuccess,null);
}


function keepSave(){
	var ab02Store=Ext.getCmp("stopInfo").store;
	for(var i=0;i<ab02Store.data.length;i++){
		ab02Store.data.itemAt(i).set("eac160","0");
	}
	

	var addStore = Ext.getCmp('stopInfo').store;	
		var listData = new Array();  
		var j=0; 
		for(var i=0; i<addStore.data.length;i++){
			var check = addStore.data.itemAt(i).get('check');
			if(check == true){
				listData[j]={};		
				listData[j].check=addStore.data.itemAt(i).get('check');		
				listData[j].aac001=addStore.data.itemAt(i).get('aac001');
				listData[j].aac003=addStore.data.itemAt(i).get('aac003');
				listData[j].aae135=addStore.data.itemAt(i).get('aae135');
				listData[j].aae140=addStore.data.itemAt(i).get('aae140');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].eac160=addStore.data.itemAt(i).get('eac160');
				listData[j].aaz002=addStore.data.itemAt(i).get('aaz002');
				listData[j].aaz308=addStore.data.itemAt(i).get('aaz308');
				j++;
			   }	
		}
		
 		if(j==0){
			odin.alert("请先勾选再点按钮");
    		return;
		}else{
			var addData = Array(j);
			for (var i = 0; i < j; i++) {
				addData[i] = new Ext.data.Record(listData[i]);
			}	
	    	addStore.removeAll();
	  		addStore.add(addData);
		}
	
	odin.getGridJsonData("stopInfo");
	odin.submit(document.stopSixMonths_wanghForm,saveSuccess,null);
}





	//////////////////变动信息超连接//////////////////////////
	function changeToUrl3(value, params, record,rowIndex,colIndex,ds){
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


//////////////////变动信息超连接//////////////////////////
	function  getChangeInfo(grid,rowIndex,e){
       var aaz002=grid.store.data.itemAt(rowIndex).get("aaz002");
       findOPSENO(aaz002,findOPSENOSuccess,null);
	}
	
	 function findOPSENOSuccess(response){
       	  var opseno=response.data;
       	  if(opseno!="0"&&opseno!=null){
       	  	  showOriOpLog(opseno);
       	  }else{
       	  	odin.alert('无操作日志信息！');
        	return;
       	  }
       }

	///////////////////界面还原///////////////////////////
	function showOriOpLog(opseno){
		var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
		var tabs=top.main.tabs;
		var aid="orioplog";
		var atitle="界面还原";
		var tab=tabs.getItem(aid);
		if (tab){tabs.remove(tab);}
		top.main.addTab(atitle,aid,src);
	}
	
	
	  function checkBoxClick(rowIndex,colIndex,dataIndex,gridName){
	  	var unitsStore=Ext.getCmp("stopInfo").store;
	  	 var check=unitsStore.data.itemAt(rowIndex).get("check");
	  	 if(check==true){
	  	 	 	unitsStore.data.itemAt(rowIndex).set("check",false);
	  	 }else{
	  	 	 	unitsStore.data.itemAt(rowIndex).set("check",true);
	  	 }
	  }
	  	
	  	
	  	var j=0;
	    function allcheckBoxClick(gridName,dataIndex){
	    	j++;
	    	var unitsStore=Ext.getCmp("stopInfo").store;
	    	if(j%2==0){
	    		for(var i=0; i<unitsStore.data.length;i++){
	    			unitsStore.data.itemAt(i).set("check",true);
	    		}
	    	}else{
	    		for(var i=0; i<unitsStore.data.length;i++){
	    			unitsStore.data.itemAt(i).set("check",false);
	    		}
	    	}
	    }

