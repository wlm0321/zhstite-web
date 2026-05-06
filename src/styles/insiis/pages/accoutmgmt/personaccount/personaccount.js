//保存操作
function save(){
    var aab023=document.all.aab023.value;
    var aab301=document.all.aab301.value;	
	var eab009=document.all.eab009.value;
	var aac031=document.all.aac031.value;
	var aae140=document.all.aae140.value;	
    var aab001=document.all.aab001.value;
	var aab002=document.all.aab002.value;	
	var eac001=document.all.eac001.value;
	var eac002=document.all.eac002.value;	
	var aae001=document.all.aae001.value;	
	var eac040=document.all.eac040.value;
	if(aae001==""||aae001==null){
		alert("请填写结息年度");
		return false;
	}
	getOldAgeAccountInfo( aab023, eab009, aab001, aab002, eac001, eac002, aac031,  aae140,aae001,aab301,eac040,getOldAgeAccountInfoSuccess,null);			
}

function  getOldAgeAccountInfoSuccess(response){
	alert("结息成功");
}


function clear(){
  odin.reset();
}


function query(){
	var aab023=document.all.aab023.value;
	 var aab301=document.all.aab301.value;	
	var eab009=document.all.eab009.value;
	var aac031=document.all.aac031.value;
	var aae140=document.all.aae140.value;	
    var aab001=document.all.aab001.value;
	var aab002=document.all.aab002.value;	
	var eac001=document.all.eac001.value;
	var eac002=document.all.eac002.value;	
	findPersonInsureInfo(aab023, eab009, aab001, aab002, eac001, eac002, aac031,  aae140,aab301,findInsureInfoSuccess,null);
}




		
	
	function findInsureInfoSuccess(response){
  		var ab02Store=Ext.getCmp("ab01").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.aab001=response.data[i].aab001;
  			ab02Data[i].data.aab004=response.data[i].aab004;
  			ab02Data[i].data.count=response.data[i].counts;
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
  		check();
	}
	
	
	function compute(){}

