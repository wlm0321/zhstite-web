var aac001;
function retrivePersonInfo(response){
	aac001=response.aac001;
	document.all.aac001.value=aac001;   	
}

function query(){
	var aab004 =document.all.aab004.value;
	var aac001  =document.all.aac001.value;

   
   var aae216 =new String((document.all.aae216.value).substr(0,4))+new String(document.all.aae216.value).substr(5,2)+new String(document.all.aae216.value).substr(8,2);		
   var aae216_1 =new String((document.all.aae216_1.value).substr(0,4))+new String(document.all.aae216_1.value).substr(5,2)+new String(document.all.aae216_1.value).substr(8,2);		
		
	if(aab004==null){
		aab004='';
	}
	if(aae216==null){
		aae216='';
	}
   if(aae216_1==null){
		aae216_1='';
	}
	if(aac001==null || aac001==''){
		aac001='';
	}
	
	 findInfomation(aac001,aab004,aae216, aae216_1,getInfoSuccess,doFail);
	
}


function getInfoSuccess(response){
	var addStore = Ext.getCmp('list').store;		
			if (response.data != null && response.data !='') {
			var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.ejc001 = response.data[i].ejc001;
				addData[i].data.aac003 = response.data[i].aac003;
				addData[i].data.aac004 = response.data[i].aac004;
				addData[i].data.aae135 = response.data[i].aae135;					
				addData[i].data.aac076 = response.data[i].aac076;	
				addData[i].data.aae041 = response.data[i].aae041;	
				addData[i].data.aae042 = response.data[i].aae042;	
				addData[i].data.ejc002 = response.data[i].ejc002;							
				addData[i].data.aae217 = response.data[i].aae217;			
				addData[i].data.eae007 = response.data[i].eae007;
				addData[i].data.eae008 = response.data[i].eae008;
				addData[i].data.aac080 = response.data[i].aac080;
				addData[i].data.aac078 = response.data[i].aac078;	
				addData[i].data.aae011 = response.data[i].aae011;
				addData[i].data.aae013 = response.data[i].aae013;				
			}
				addStore.removeAll();
				addStore.add(addData);
		}else{
			addStore.removeAll();
		}
}
//校验失败
function doFail(response){
	odin.showErrorMessage(response);
} 
function clear(){}
function compute(){}
function save(){}

