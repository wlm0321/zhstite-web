  function doSelect(record){
  	document.all.aac001.value=record.aac001;
	query();
  }
  function doReset(){
  	odin.reset();
  }
  
  function save(hkc001){
  	var hkc075=document.all.hkc075.value;
  	if(hkc075==null||hkc075==""){
  		alert("请先输入公示结束时间！"); 
  		return;
  	}
  	 var grid=Ext.getCmp("grid2").store;
  	 for(var i=0;i<grid.data.length;i++){
  	 	if(grid.data.itemAt(i).get("hkc001")==hkc001){
  	 		document.all.aac003.value=grid.data.itemAt(i).get("aac003");
  	 		document.all.aae135.value=grid.data.itemAt(i).get("aae135");
  	 		document.all.aac001.value=grid.data.itemAt(i).get("aac001");
  	 	}
  	 }
  	 document.all.hkc001.value=hkc001;
  	 //alert(document.all.aac001.value);
  	 odin.submit(PublicPrintForm,saveSucc,saveFail);
  }
  function saveFail(response){
  	odin.showErrorMessage(response);
	odin.reset();
	return;
  }
  function saveSucc(response){
  	var hkc001=document.all.hkc001.value;
  	var grid=Ext.getCmp('grid2').store;
    var data=grid.data;
    var count = data.length;
    for(var i=0;i<count;i++){
    	if(data.itemAt(i).get("hkc001")==hkc001){
    		grid.remove(data.itemAt(i));
    	}
	}  
  }
  function query(){
  	var aac001=document.all.aac001.value;
  	getPeopleArchiveQuery(aac001,getPeopleArchiveQuerySuccess,getPeopleArchiveQueryFail);
  }


  function getPeopleArchiveQuerySuccess(response){
  	var personChangeStore=Ext.getCmp("grid2").store;
  		var personChangeData=new Array(response.data.personInsureChangeLst.length);
  		//alert(odin.encode(response.data.personInsureChangeLst));
  		for(var i=0;i<response.data.personInsureChangeLst.length;i++){
  			personChangeData[i]=new Ext.data.Record({});
  			personChangeData[i].data.aae284=response.data.personInsureChangeLst[i].aae284; 
  			personChangeData[i].data.aaz002=response.data.personInsureChangeLst[i].aaz002;
  			personChangeData[i].data.aaa121=response.data.personInsureChangeLst[i].aaa121;
            personChangeData[i].data.aae002=response.data.personInsureChangeLst[i].aae002;					
  			personChangeData[i].data.aae217=odin.Ajax.formatDateTime(response.data.personInsureChangeLst[i].aae217);
  			personChangeData[i].data.aae011=response.data.personInsureChangeLst[i].aae011;		
  			personChangeData[i].data.opseno=response.data.personInsureChangeLst[i].opseno;
  			personChangeData[i].data.aac001=response.data.personInsureChangeLst[i].aac001;
  			personChangeData[i].data.hkc001=response.data.personInsureChangeLst[i].hkc001;
  			personChangeData[i].data.aac003=response.data.personInsureChangeLst[i].aac003;
  			personChangeData[i].data.aae135=response.data.personInsureChangeLst[i].aae135;
  			var hkc001=response.data.personInsureChangeLst[i].hkc001;
  			var aac003=response.data.personInsureChangeLst[i].aac003;
  			var aae135=response.data.personInsureChangeLst[i].aae135;
  			//alert(response.data.personInsureChangeLst[i].hkc001);
  			personChangeData[i].data.aaa='<a href=javascript:save('+hkc001+');>打印</a>'
  		}  		
  		personChangeStore.removeAll();
  		personChangeStore.add(personChangeData);
  }
  
  ////////////////回调失败////////////
     function  getPeopleArchiveQueryFail(response){
        odin.showErrorMessage(response);
     }
     
     
     

//////////////////获取业务的操作日志////////////////////////////
	function getChangeInfo(grid,rowIndex,e){
        var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
        showOriOpLog(opseno);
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
	
	
	//////////////////变动信息超连接//////////////////////////
	function changeToUrl(value, params, record,rowIndex,colIndex,ds){
       var aaz002=record.data.aaz002;
       var changeFlag=record.data.changeFlag;
       var archiveFlag=record.data.archiveFlag;
       var propertyFlag=record.data.propertyFlag;
	   if(value!=""&&value!=null){
	      return "<a href='javascript:openWindow("+aaz002+","+changeFlag+","+archiveFlag+","+propertyFlag+");'>"+value+"</a>";
	   }   
	}

