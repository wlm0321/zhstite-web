function findPersonInfo(response){
     var aac001=response.aac001; 
     document.all.aac001.value=aac001;
     getCardInfoByaac001(aac001,getCardInfoByaac001Succ,null); 
}
function getCardInfoByaac001Succ(response){
   var ab02Store=Ext.getCmp("ab02").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aac004=response.data[i].aac004;
  			ab02Data[i].data.eac001=response.data[i].eac001;
  			ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  			ab02Data[i].data.eac115=response.data[i].eac115;
  			ab02Data[i].data.eac116=response.data[i].eac116;
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}

		/**
		*查询单位要发卡的信息
		*/
	function getOrgInfo(response){
		var eab001=response.data.eab001;
		if(eab001!=""){
	        var sql="Select a.Aac001, b.Aae135, b.Aac003, b.Aac004, a.Eac051, b.Eac001 From Acc2 a, Ac01 b Where a.Eab001 = '"+eab001+"'" +
	        		" And a.Aac001 = b.Aac001 And a.eaz117='1'";
	        var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('ab02', params);
		}
	}
function  getCardInfoByAaz001Succ(response){
 var ab02Store=Ext.getCmp("ab02").store;
     var ab02Data=new Array(response.data.length);
  	 for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  			ab02Data[i].data.check=true;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aac004=response.data[i].aac004;
  			ab02Data[i].data.eac001=response.data[i].eac001;
  			ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  			ab02Data[i].data.eac115=response.data[i].eac115;
  			ab02Data[i].data.eac116=response.data[i].eac116;
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
}
function clear(){
   odin.reset();
}
function save(){
 odin.ext.getCmp('ab02').stopEditing();
 odin.getGridJsonData("ab02");   
 odin.submit(document.sendCardRegForm,saveInfoSuccess,null); 
}
function saveInfoSuccess(response){
  odin.alert("发卡成功",doOther);
}
function doOther(){
   var eab001 = document.all.eab001.value;
   var aac001 = document.all.aac001.value;
   if(eab001==""&&aac001!=""){
     if(confirm("是否打印领卡单？")){
				odin.billPrint("YW01010039","","aac001 "+aac001,true);
			}
   }else if(eab001!=""&&aac001==""){
    if(confirm("是否打印领卡单？")){
      odin.billPrint("YW01010040","","eab001 "+eab001,true);
      }
   }
  odin.reset();
}
function query(){
}
function compute(){}

