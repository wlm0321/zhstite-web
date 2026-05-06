  var aac001;
  function checkPersonInfo(record){
       	var addStore1 = Ext.getCmp('list2').store;
    	 addStore1.removeAll();
    	  var addStore2 = Ext.getCmp('list2').store;
    	 addStore2.removeAll();
    	 
  	    aac001=record.aac001;
  		document.all.aac001.value=aac001;
  		document.all.eac001.value=record.eac001;
  		document.all.aac003.value=record.aac003;
  		document.all.aae135.value=record.aae135;
		
  	}
  	
  	 function clear(){
     	odin.reset();
}

function query(){}
     
function compute(){}
     
function save(){
	odin.ext.getCmp('list2').stopEditing(); 
	     odin.getGridJsonData("list2");
	     
	     	odin.ext.getCmp('list1').stopEditing(); 
	     odin.getGridJsonData("list1");
	     
     	var ab02Store=Ext.getCmp("list1").store;
  		var ab02Data=new Array(ab02Store.data.length);
  		if(ab02Store.data.length==0){
  			var aae030=document.all.aae030.value;
  			if(aae030==""||aae030==null){
  				alert("此人没有待遇享受请填写待遇享受开始时间和待遇享受结束时间");
  				return false;
  			}
  		}
  		
  		var aae031=document.all.aae031.value;
  		if(aae031==""||aae031==null){
  				aae031=0;
  			}
  		
	     
	    odin.submit(document.insureAccount_wanghForm,saveSucc,saveFail);
	
}


 function saveSucc(response){
      	odin.alert('保存成功');
      	odin.reset();
      }
      
          function saveFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

function checkac41(){
	if(aac001==null||aac001==""){
		alert("请先选择人员");
		odin.reset();
	}
	
	var eac151=document.all.eac151.value;
	if(eac151!=""||eac151==null){
		eac151="";
	}
	checkac41Info(aac001,eac151,checkac41InfoSuccess,null);
	checkkc51Info(aac001,checkkc51InfoSuccess,null);
}

function checkac41InfoSuccess(response){
	var addStore = Ext.getCmp('list2').store;
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			var i;
			for (i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aaz224 = response.data[i].aaz224;
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.eac151 = response.data[i].eac151;
				addData[i].data.aae003 = response.data[i].aae003;
				
			}
			addStore.removeAll();
			addStore.add(addData);
		}else{
			alert("无未到账的数据");
		}
}


function checkkc51InfoSuccess(response){
	var addStore = Ext.getCmp('list1').store;
		if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			var i;
			for (i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.ekz004 = response.data[i].ekz004;
				addData[i].data.eae020 = response.data[i].eae020;
				addData[i].data.akc021 = response.data[i].akc021;
				addData[i].data.aae030 = response.data[i].aae030;
				addData[i].data.aae031 = response.data[i].aae031;
				addData[i].data.aae100 = response.data[i].aae100;
			}
			addStore.removeAll();
			addStore.add(addData);
		}
}
	

