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
	var ejc014=document.all.ejc014s.value;
	if(aa==null){
		aa='';
	}
	

	if(ejc014==null){
		ejc014='';
	}	
	if(bb==null){
		bb='';
	}
	if(aac001==null){
		aac001='';
	}
	 findInfomation(ejc014,aac001,aa,bb,getInfoSuccess,failfun);
}
function getInfoSuccess(response){	
		canPrint = true; 
			var addStore = Ext.getCmp('list').store;		
			if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.ejc014 = response.data[i].ejc014;
				addData[i].data.aae135 = response.data[i].aae135;
				addData[i].data.eac046 = response.data[i].eac046;				
				addData[i].data.eab036 = response.data[i].eab036;
				addData[i].data.sprq = response.data[i].sprq;
				addData[i].data.ffrq = response.data[i].ffrq;
				addData[i].data.aae011 = response.data[i].aae011;
				addData[i].data.ejc001 = response.data[i].ejc001;
				addData[i].data.aae013 = response.data[i].aae013;
				addData[i].data.xh = response.data[i].xh;				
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
    

