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
			ab02Data[i].data.eac160="1";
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

function query(){
	var aac001 = document.all.aac001.value;
	findStopInfo(aac001,findSuccess,findFail);
}



function saveSuccess(response){
	alert("保存成功");
	odin.reset();
}

function stopSave(){
	odin.getGridJsonData("stopInfo");
	odin.submit(document.stop221sixmonthsForm,saveSuccess,null);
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
	    
function excuteExcel(){
	 
	    var gridData=readExcel("3");
 		var nostopInfoStore=Ext.getCmp("nostopInfo").store;
  		var nostopInfoData=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			nostopInfoData[i]=new Ext.data.Record({}); 
	            nostopInfoData[i].data.check=true;
	  			nostopInfoData[i].data.aac003=gridData[i][1];//姓名
	  			nostopInfoData[i].data.aae135=gridData[i][2];//身份证
	  			//nostopInfoData[i].data.aac003="劳木金";//姓名
	  			//nostopInfoData[i].data.aae135="330411194808190210";//身份证
	  		}  		
	  		nostopInfoStore.removeAll();
	  		nostopInfoStore.add(nostopInfoData); 
        }
        var nostopInfoJson = odin.getGridJsonData("nostopInfo"); 
        //checkPersonBatchInsure(ac01Json,aaz001,time,checkPersonBatchInsureSuccess,checkfail);    	
}



function nostop(){
	var nostopInfoJson = odin.getGridJsonData("nostopInfo");
	//nostopSave
	nostopSave(nostopInfoJson, nostopSaveSucc, null);
	
}

function nostopSaveSucc(response){
	//alert(response.data);
	document.all.aaz002.value = response.data;
}

