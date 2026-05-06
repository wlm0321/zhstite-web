       	////////////控制日期格式////////////
 	function time(){
		var data=SysParam.opym;
		document.all.aae035_str.value=data;
	}


	////////////////////修改本次参保时间//////////////////////////
     function changeTime(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date;
     	var aae035_time=date;
     	var data=SysParam.opym;
     	if(aae035_time>data){
     		alert("参保时间大于经办时间");
     		document.all.aae035_str.value=SysParam.opym;
				return;
     	}
     }
     
     
          //////////////////////盘片导入//////////////////////////////
     function  excuteExcel(){
		var gridData=readExcel("3");
 		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array();
  		var date=new Date();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ac01Data[i]=new Ext.data.Record({}); 
	            ac01Data[i].data.check=true;
	            ac01Data[i].data.num=gridData[i][0];//序号
	  			ac01Data[i].data.aac003=gridData[i][1];//姓名
	  			ac01Data[i].data.aae135=gridData[i][2];//身份证
	  		}  		
	  		ac01Store.removeAll();
	  		ac01Store.add(ac01Data); 
        }
        var ac01Json = odin.getGridJsonData("ac01"); 
        checkPersonBatchInsure(ac01Json,checkPersonBatchInsureSuccess,checkfail);  
	 }
	 
	 function checkfail(response){
	 	odin.showErrorMessage(response);
		odin.reset();
	 }
	 
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkPersonBatchInsureSuccess(response){
  		var ac01Store=Ext.getCmp("ac01").store;
  		var ac01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ac01Data[i]=new Ext.data.Record({}); 	
            ac01Data[i].data.check=response.data[i].check;
            ac01Data[i].data.num=Ext.getCmp("ac01").store.data.itemAt(i).get('num');//序号
     		ac01Data[i].data.aac001=response.data[i].aac001;//人员ID
     		ac01Data[i].data.eac001=response.data[i].eac001;//人员ID
	  		ac01Data[i].data.aac003=response.data[i].aac003;//姓名
	  		ac01Data[i].data.aae135=response.data[i].aae135;//身份证
	  		ac01Data[i].data.aab001=response.data[i].aab001;//人员ID
	  		ac01Data[i].data.aab004=response.data[i].aab004;//人员ID
	  		ac01Data[i].data.aaz159=response.data[i].aaz159;//人员ID
  			ac01Data[i].data.error=response.data[i].error;
  		}  		
  		ac01Store.removeAll();
  		ac01Store.add(ac01Data); 	 	
	 }
     
     
    function query(){}
	function compute(){}
	function clear(){
		odin.reset();
	}
	
	 //////////////////根据变动类型过滤变动原因////////////////////
	function filterAae160(){
		var aae160;
	   odin.loadDataForSelectStore('aae160','AAE160',"08",null);
	   odin.setSelectValue("aae160",aae160);

    }
     
     function save(){
     	var time = document.all.aae035_str.value;
		document.all.aae035.value =time.replace(/\s|\-/g, "");		
     	
     	var addStore = Ext.getCmp('ac01').store;	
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
				listData[j].aae035=addStore.data.itemAt(i).get('aae035');
				listData[j].aaz159=addStore.data.itemAt(i).get('aaz159');
				listData[j].eac001=addStore.data.itemAt(i).get('eac001');
				listData[j].aab001=addStore.data.itemAt(i).get('aab001');
				listData[j].aab004=addStore.data.itemAt(i).get('aab004');
				j++;
			   }	
		}
		
 		if(j==0){
			odin.alert("请先选中人员");
    		return;
		}
     	var addData = Array(j);
		for (var i = 0; i < j; i++) {
			addData[i] = new Ext.data.Record(listData[i]);
		}	
    	addStore.removeAll();
  		addStore.add(addData);
  		
  		odin.ext.getCmp('ac01').stopEditing(); 
      	odin.getGridJsonData("ac01"); 
  		odin.submit(document.bathAlertretretireForm,saveSuccess,failfun);
     }
     
     	 ////////////////////////回调失败////////////////////
	 function failfun(response){
	 	odin.showErrorMessage(response);
	 	//	odin.reset();
	 }
	 
	     ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		odin.reset();
	}

