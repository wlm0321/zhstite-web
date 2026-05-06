
function orgSearch(){
	var rs=OrgIntelligentSearch();
    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
     	alert("无此单位");
    }
}

function clear(){}

function query(){}

function compute(){}

function save(){
	odin.getGridJsonData("grid");
	odin.submit(document.landlessbatchinsForm, saveSucc, null);
}

function saveSucc(){
	alert("保存成功");
	odin.reset();
}

function excuteExcel(){
	var gridData=readExcel("3");
	var listData=new Array();
    if(gridData!=null){
	  	for(var i=1;i<gridData.length;i++){
	  		listData[i-1]={}; 
            listData[i-1].aac003=gridData[i][0];//姓名
	  		listData[i-1].aae135=gridData[i][1];//身份证
	  		
	  		if(gridData[i][2] == "A"){
	  			
	  			listData[i-1].aaz289 = "1301";
	  		}
	  		else if(gridData[i][2] == "B"){
	  			listData[i-1].aaz289 = "1302";
	  		}
	  		else if(gridData[i][2] == "C"){
	  			listData[i-1].aaz289 = "1303";
	  		}
	  	}		  		
		var queryData = Ext.util.JSON.encode(listData);
		checkPersonInfo(queryData,checkSucc,null);
	}
}

function checkSucc(response){
	var batchinsListStore = Ext.getCmp("grid").store;
	var errorListStore = Ext.getCmp("grid_error").store;
	var rs = new Array();
    var rs1 = new Array();
    	
    var j=0;
    var k=0;
    	
  	for(i=0;i<response.data.length;i++){
  		if(response.data[i].flag=='1'){
  			rs[j] = new Ext.data.Record(response.data[i]);
  			j++;
  		}else if(response.data[i].flag=='0'){
  			rs1[k] = new Ext.data.Record(response.data[i]);
  			k++;
  		}
    }
	batchinsListStore.removeAll();
  	batchinsListStore.add(rs);
  		
  	errorListStore.removeAll();
  	errorListStore.add(rs1);
}

