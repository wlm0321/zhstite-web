
function getInfo(){
	var type = document.all.type.value;
	getApplyInfo(type,getApplyInfoSucc,null);
}

function getApplyInfoSucc(response){
	var gridStore=odin.ext.getCmp("grid").store;
        var grid1Data=new Array(response.data.length);
  	    for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.check=true;
  			grid1Data[i].data.id=(response.data[i])[0];
  			grid1Data[i].data.aac001=(response.data[i])[1];
  			grid1Data[i].data.eac001=(response.data[i])[2];
  			grid1Data[i].data.aac003 = (response.data[i])[3];
  			grid1Data[i].data.aae135 = (response.data[i])[4];
  			grid1Data[i].data.aaz289=(response.data[i])[5];
  			grid1Data[i].data.aae036=(response.data[i])[6];
  			grid1Data[i].data.type = (response.data[i])[7];
  		}  		
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
}



function check(){
	var store = odin.ext.getCmp('grid').store;
	var mark=false;
		for(var i=0;i<store.getCount();i++){
		  	rs=store.getAt(i);
		  	if(rs.get('check')==true){
				  mark=true;
		  	}
		}
		if(mark){
	        var gridJson = odin.getGridJsonData("grid");
     		checkMSG(gridJson,getCheckSuccess,null); 
 			
		}else{
			alert("先勾选再审查！！！");
		}

}

function getCheckSuccess(response){

		var gridStore=Ext.getCmp("grid").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({}); 
  			grid1Data[i].data.check=response.data[i].check;
  			grid1Data[i].data.msg=response.data[i].msg;
  			grid1Data[i].data.id = response.data[i].id;
  			grid1Data[i].data.aac001 = response.data[i].aac001;
  			grid1Data[i].data.eac001 = response.data[i].eac001;
  			grid1Data[i].data.aac003 = response.data[i].aac003;
  			grid1Data[i].data.aae135 = response.data[i].aae135;
  			grid1Data[i].data.aaz289 = response.data[i].aaz289;
  			grid1Data[i].data.aae036 = response.data[i].aae036;
  			grid1Data[i].data.type = response.data[i].type;
  		}
  		gridStore.removeAll();
  		gridStore.add(grid1Data);
  		
}

function onSave(){
	
}

function savefail(){
	
}

function clear(){
	
}

