function checkRetrieAdminAudit(response){
		odin.setSelectValue("aka121","");
		var aac001=response.aac001;
		var aac003=response.aac003;
    	document.all.aac001.value=aac001;
    	document.all.aac003.value=aac003;
    	odin.ext.getCmp('grid1').store.removeAll();
    	var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;
    	odin.setSelectValue("aka121","");
		odin.setSelectValue("eka003","0");
  		document.all.aaz267.value="";
		document.all.aae031.value="";
		document.all.ekz001.value="";
		document.all.eka002.value="";
		document.all.aae013.value="";
		document.all.aae005.value="";
		document.all.flag1.value="";
		checkMsgInfo(aac001,isTheBodySuccess,doFail,true,true);
	}
    function isTheBodySuccess(response){
		/**if(!(response.data.flag == 0)){
			alert("该人员已登记,不允许重复登记！");
			}*/
		odin.ext.getCmp('grid1').store.removeAll();
		var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;
		var gridStore=Ext.getCmp("grid1").store;
 		var gridData=new Array(response.data.kc20List.length); 
		for(var i=0;i<response.data.kc20List.length;i++){		
			gridData[i]=new Ext.data.Record({});
	  		gridData[i].data.aaz267=(response.data.kc20List[i])[0].aaz267;
			gridData[i].data.aae030=(response.data.kc20List[i])[0].aae030;
			gridData[i].data.aae031=(response.data.kc20List[i])[0].aae031;
			gridData[i].data.ekz001=(response.data.kc20List[i])[1].ekz001;
			gridData[i].data.eka002=(response.data.kc20List[i])[1].eka002;
			gridData[i].data.eka003=(response.data.kc20List[i])[1].eka003;
			gridData[i].data.aka121=(response.data.kc20List[i])[1].aka121;
			gridData[i].data.aka120=(response.data.kc20List[i])[1].aka120;
			gridData[i].data.aka030=(response.data.kc20List[i])[1].aka030;
			gridData[i].data.aae005=(response.data.kc20List[i])[1].aae005;
			gridData[i].data.aae011=(response.data.kc20List[i])[0].aae011;
			gridData[i].data.aae036=odin.Ajax.formatDateTime((response.data.kc20List[i])[0].aae036);
			gridData[i].data.aae013=(response.data.kc20List[i])[1].aae013;
			}
		gridStore.removeAll();
		gridStore.add(gridData);
	}
    function openQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
		if(rs){
			document.all.aaz286.value=rs.aaz107;
			odin.setSelectValue('aae044',rs.aae044);
			document.all.akb0201.value=rs.akb020;
		}	
	}
 	function success(response){
		alert("操作成功!");
		var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;
		odin.setSelectValue("aka121","");
		odin.setSelectValue("eka003","0");
  		document.all.aaz267.value="";
		document.all.aae031.value="";
		document.all.ekz001.value="";
		document.all.eka002.value="";
		document.all.aae013.value="";
		document.all.flag1.value="";
		document.all.aae005.value="";
		odin.ext.getCmp('grid1').store.removeAll();
		var aac001=document.all.aac001.value;
		checkMsgInfo(aac001,isTheBodySuccess,doFail);
		}
	function doFail(){
		alert("该人员不允许登记!");
		odin.reset();
	}
	function doTime(obj){
		var thisTime = obj.value.replace(/-/g,"");
		if(thisTime==""){
			obj.value="";
		}else{
			obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
		}
	}
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}

    function save(){
   		if(document.all.aac001.value==""){
	     	alert("请选择人员！");
		    return false;   
	    }
	    if(document.all.aka121.value==""){
	     	alert("特殊病种不能为空！");
		    return false;   
	    }
	    if(document.all.aae030.value==""){
	     	alert("开始日期不能为空！");
		    return false;
	    }
	    if(document.all.eka002.value==""){
	     	alert("证书号不能为空！");
		    return false;
	    }
	    if(document.all.eka003.value==""){
	     	alert("请选择并发症标志！");
		    return false;
	    }
	    document.all.flag.value="1";
		odin.submit(document.all.adrForm,success,null);
	}
	function deleteInfo(){
		document.all.flag.value="2";
		odin.submit(document.all.adrForm,success,null);
	}
	function checkItem(e){ 
        var grid = e.grid;
        var field = e.field;
        var row = e.row;
        var column = e.column;
        var rowData = grid.store.getAt(row);
        var value=odin.ext.getCmp('grid1').store.getAt(row).get('aka084');
        if(value=="1"){
        	 e.cancel=true;
        }
        var aae140 = rowData.get('aae140');
        if(field == 'aaa157'){
           odin.loadDataForSelectStore('aae140_filter','AAA157',aae140,null);
        }			
	}
	function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
  		document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
		document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
		document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
		document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
		document.all.eka002.value=ds.itemAt(rowIndex).get("eka002");
		odin.setSelectValue("eka003",ds.itemAt(rowIndex).get("eka003"));
		document.all.ekz001.value=ds.itemAt(rowIndex).get("ekz001");
		document.all.aka120.value=ds.itemAt(rowIndex).get("aka120");
		odin.setSelectValue("aka121",ds.itemAt(rowIndex).get("aka121"));
		document.all.aae005.value=ds.itemAt(rowIndex).get("aae005");
		document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
	}
    function query(){}
	function clear(){}
	function getAka035(){
		var oiDTO = {};
  		getAka035KeyAndValue(oiDTO,getAka035KeyAndValueSuccess,null); 
	}
	
	function getAka035KeyAndValueSuccess(response){
       for(var i=0;i<response.data.length;i++){
       odin.reSetSelectData('aka121',response.data);
	   odin.setSelectValue('aka121',response.data[i].value);
	   }  
    }
    function getInfo(){
        document.all.flag1.value="1";
    	document.all.aka120.value=document.all.aka121.value;
    }
    

