    ////////////////////无社保扫描无二代////////////////////  
	function changeNoPhoto(){
        var noall=document.all.nophoto.checked;
        if(noall==true){
        	document.all.nophoto.checked=true;
        	document.all.havephoto.checked=false;
        }  	
	}

function changeHavePhoto(){
    var havephoto=document.all.havephoto.checked;
    if(havephoto==true){
        	document.all.nophoto.checked=false;
        	document.all.havephoto.checked=true;
        }  	
   }
function findPersonInfo(response){
     var aac001 = response.aac001; 
     var aae135 = response.aae135;
     document.all.aac001.value=aac001;
     document.all.aae135.value=aae135;
}
	function query(){
	    var eab001 = document.all.eab001.value;
	    var aae135 = document.all.aae135.value;
	    var eac052 = document.all.eac052.value;
	    var flag1  = document.all.nophoto.checked;
	    var flag2 =  document.all.havephoto.checked;
	    var eac116 = document.all.eac116.value;
	    getMadeCardInfo(eab001,aae135,eac052,eac116,flag1,flag2,getMadeCardInfoSuccess,null);
	}
	function getMadeCardInfoSuccess(response){
		var ab02Store=Ext.getCmp("ab02").store;
	    var ab02Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});
  		  	ab02Data[i].data.aae135=response.data[i].aae135;
  			ab02Data[i].data.aac003=response.data[i].aac003;
  			ab02Data[i].data.aac001=response.data[i].aac001;
  			ab02Data[i].data.aac004=response.data[i].aac004;
  			ab02Data[i].data.eac051=response.data[i].eac051;
  			ab02Data[i].data.eac115=response.data[i].eac115;
  			ab02Data[i].data.eac116=response.data[i].eac116;
            ab02Data[i].data.eac052=response.data[i].eac052;
            ab02Data[i].data.eaz044=response.data[i].eaz044;
            ab02Data[i].data.eaz045=response.data[i].eaz045;
  		}  		
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data);
 }
	function compute(){}
    function save(){}
    function clear(){
     odin.reset();
    }
    	function billPrintData(){
	 	var aaz001=document.all.aaz001.value;
	 	var orgStore=Ext.getCmp("orgstat").store;
        for(var i=0;i<orgStore.data.length;i++){	
        	var aaz001=orgStore.data.itemAt(i).get('aaz001');
        	if(aaz001==""){
	 		alert("请选择要打印照片的单位");
	 		return false;
	 	    }
	     	odin.billPrint("YW01010034",""," aaz001 "+aaz001,false);
        }
	 }   
	 
	 function showphoto(grid,rowIndex,e){
	 	var record = grid.store.data.itemAt(rowIndex);
	    var aac001 = record.data.aac001;
	    var rs=window.showModalDialog(contextPath+"/pages/cardmgmt/madecardinfoquery/PersonPhoto.jsp?aac001="+aac001,null,"help:no;status:no;dialogWidth:45;dialogHeight:29");	
	 }

