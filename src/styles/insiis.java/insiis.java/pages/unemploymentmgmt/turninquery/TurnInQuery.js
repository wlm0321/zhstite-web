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
	var eac170=document.all.eac170.value;
	var eac071=document.all.eac071.value;
	var ejc003=document.all.ejc003.value;
	var aac077=document.all.aac077.value;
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
	if(aac077==null){
		aac077='';
	}
	 findInfomation(ejc001,aac001,aa,bb,eac170,eac071,ejc003,aac077, getInfoSuccess,failfun);
}
function getInfoSuccess(response){	
		canPrint = true; 
		  var aaa=0;
		  var bbb=0;
			var addStore = Ext.getCmp('list').store;		
			if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.ejc001 = response.data[i].ejc001;
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.aac004 = response.data[i].aac004;
				addData[i].data.aae135 = response.data[i].aae135;
				addData[i].data.eac170 = response.data[i].eac170;	
				addData[i].data.eac071 = response.data[i].eac071;	
				addData[i].data.aac076 = response.data[i].aac076;	
				addData[i].data.aae041 = response.data[i].aae041;	
				addData[i].data.aae042 = response.data[i].aae042;	
				addData[i].data.ejc002 = response.data[i].ejc002;				
				addData[i].data.ejc003 = response.data[i].ejc003;
				addData[i].data.aae217 = response.data[i].aae217;
			//	addData[i].data.eac072 = response.data[i].eac072;
				addData[i].data.aac077 = response.data[i].aac077;
				addData[i].data.eae007 = response.data[i].eae007;
				addData[i].data.eae008 = response.data[i].eae008;
				addData[i].data.aac080 = response.data[i].aac080;
				addData[i].data.aac078 = response.data[i].aac078;	
				addData[i].data.aae011 = response.data[i].aae011;
				addData[i].data.aae013 = response.data[i].aae013;	
				aaa=aaa+1;					
				bbb=bbb+response.data[i].ejc003;
					
			}
				addStore.removeAll();
			addStore.add(addData);
		}else{
			addStore.removeAll();
		}			
			document.all.tolnum.value=aaa;	
			document.all.tolcount.value=bbb;	
						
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
    

