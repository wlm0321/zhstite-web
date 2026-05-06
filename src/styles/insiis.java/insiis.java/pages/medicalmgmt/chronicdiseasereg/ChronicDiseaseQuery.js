
function checkRetrieAdminAudit(response){
	odin.setSelectValue("aka121","");
	odin.setSelectValue("aae044","");
	var aac001=response.aac001;
	var aac003=response.aac003;
	document.all.aac001.value=aac001;
	document.all.aac003.value=aac003;
  	odin.ext.getCmp('grid1').store.removeAll();
    
    document.all.aaz267.value="";
    document.all.aaz107.value="";
    document.all.aae030.value="";
    document.all.aae031.value="";
    document.all.aac003s.value="";
    document.all.aae031.value="";
    document.all.ake024.value="";   
    document.all.flag1.value="";
	queryHistory(aac001,queryHistorySuccess,doFail);
	
}

	function queryHistorySuccess(response){
		if((response.data.flag == "-1")){
			if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
				odin.reset();
			} 
		}
		odin.ext.getCmp('grid1').store.removeAll();
		var gridStore=Ext.getCmp("grid1").store;
 		var gridData=new Array(response.data.length);
		for(var i=0;i<response.data.kc66List.length;i++){	
			gridData[i]=new Ext.data.Record({});
			gridData[i].data.fymx="药品明细";
			gridData[i].data.aaz267=(response.data.kc66List[i])[0].aaz267;
	  		var aae030=(response.data.kc66List[i])[0].aae030;
	  		var aae031=(response.data.kc66List[i])[0].aae031;
			var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
			if(aae031!=null && aae031 !=0){
				var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);
			} else {
				var b="";
			}
			gridData[i].data.aae030=a;
			gridData[i].data.aae031=b;
			gridData[i].data.aka121=(response.data.kc66List[i])[1].aka121;
			gridData[i].data.aka120=(response.data.kc66List[i])[1].aka120;
			gridData[i].data.aaz107=(response.data.kc66List[i])[1].aaz107;
			gridData[i].data.aae044=(response.data.kc66List[i])[2].aae044;
			gridData[i].data.ake024=(response.data.kc66List[i])[1].ake024;
			gridData[i].data.aac003=(response.data.kc66List[i])[1].aac003;
			gridData[i].data.eka010=(response.data.kc66List[i])[0].eka010;
			gridData[i].data.aae013=(response.data.kc66List[i])[0].aae013;
			gridData[i].data.gah001=(response.data.kc66List[i])[1].gah001;
		}
		gridStore.removeAll();
		gridStore.add(gridData);
	}
	
	function doFail(response){
		odin.showErrorMessage(response);
	}
	
	function costList(costlist,params,record,rowIndex){
		var row= rowIndex;
		
		var aaz267=record.data.aaz267;
		var fla='药品明细';
//		if(aaz216==null){
//			fla="";
//		}
	    return	"<a href='javascript:showDetail1("+aaz267+")'>"+fla+"</a>";
	}
	
	function showDetail1(aaz267){
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/chronicdiseasereg/ChronicDiseaseDrugList.jsp?aaz267="+aaz267,null,"help:no;status:no;dialogWidth:60;dialogHeight:40");
	}
	
	function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
  		document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
		document.all.aka120.value=ds.itemAt(rowIndex).get("aka120");
		odin.setSelectValue("aka121",ds.itemAt(rowIndex).get("aka120"));
		document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
		document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
		document.all.aac003s.value=ds.itemAt(rowIndex).get("aac003");
		document.all.aaz107.value=ds.itemAt(rowIndex).get("aaz107");
		document.all.ake024.value=ds.itemAt(rowIndex).get("ake024");
	    document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
        odin.setSelectValue("aae044",ds.itemAt(rowIndex).get("aae044"));
        document.all.gah001.value=ds.itemAt(rowIndex).get("gah001");
	}


