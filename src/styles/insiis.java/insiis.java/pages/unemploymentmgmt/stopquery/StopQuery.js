	var aac001;
	var aae135;
	var aac003;
	var aa;
	var bb;
	var ejc001
	var canPrint = false; 
function checkEnterbenefitConfirm(response){
	 aac001=response.aac001; 	
	 aae135=response.aae135; 
	 aac003=response.aac003; 
	 document.all.aac001.value=response.aac001; 	  
}

function doQuery(){
	 aa=document.all.aa.value;
	 bb=document.all.bb.value;
	var ejc001=document.all.ejc001.value;
	if(aa==null){
		aa='';
	}
	if(ejc001==null){
		ejc001='';
	}	
	if(bb==null){
		bb='';
	}
	if(aac001==null){
		aac001='';
	}
	 findInfomation(ejc001,aac001,aa,bb,getInfoSuccess,failfun);
}
function getInfoSuccess(response){	
		canPrint = true; 
			var addStore = Ext.getCmp('list').store;		
			if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.ejc001 = response.data[i].ejc001;
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.aae135 = response.data[i].aae135;
				addData[i].data.ajc097 = response.data[i].ajc097;				
				addData[i].data.eae007 = response.data[i].eae007;
				addData[i].data.eae008 = response.data[i].eae008;
				addData[i].data.ajc059 = response.data[i].ajc059;
				addData[i].data.aab004 = response.data[i].aab004;
				addData[i].data.ejc007 = response.data[i].ejc007;
				addData[i].data.aae013 = response.data[i].aae013;
			}
				addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
				}		
	}

function failfun(response){				
		odin.showErrorMessage(response);	
		odin.reset();
	}




function doChangeDate(obj){
		var date=obj.value;
		if(date==""){
			return;
		}
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);

    }
    
function defaultSumRender(v, params, data){
	return odin.round(v,2);
}
   
function expExcelData1(){
		expExcel("list");
	}   
   
   
    

