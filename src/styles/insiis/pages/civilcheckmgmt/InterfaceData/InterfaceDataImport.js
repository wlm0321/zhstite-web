//BankCountImport 参考内容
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
	var benefitListStore=Ext.getCmp("grid").store;
	 	var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 
	  		saveData[j]={};
	  		saveData[j].eab009=benefitListStore.data.itemAt(i).get('eab009');
			saveData[j].eab030=benefitListStore.data.itemAt(i).get('eab030');
			saveData[j].aac003s=benefitListStore.data.itemAt(i).get('aac003s');
			saveData[j].aae135s=benefitListStore.data.itemAt(i).get('aae135s');
			saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
			saveData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
			//saveData[j].aae135=benefitListStore.data.itemAt(i).get('hkc142');
			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
			saveData[j].hkc001=benefitListStore.data.itemAt(i).get('hkc001');
			saveData[j].hkc201=benefitListStore.data.itemAt(i).get('hkc201');
			saveData[j].hkc202=benefitListStore.data.itemAt(i).get('hkc202');
			saveData[j].hkc203=benefitListStore.data.itemAt(i).get('hkc203');
			saveData[j].hkc204=benefitListStore.data.itemAt(i).get('hkc204');
			saveData[j].hkc205=benefitListStore.data.itemAt(i).get('hkc205');
			saveData[j].hkc206=benefitListStore.data.itemAt(i).get('hkc206');
			saveData[j].hkc207=benefitListStore.data.itemAt(i).get('hkc207');
			saveData[j].hkc208=benefitListStore.data.itemAt(i).get('hkc208');
			saveData[j].hkc209=benefitListStore.data.itemAt(i).get('hkc209');
			saveData[j].hkc210=benefitListStore.data.itemAt(i).get('hkc210');
			saveData[j].hkc211=benefitListStore.data.itemAt(i).get('hkc211');
			saveData[j].hkc212=benefitListStore.data.itemAt(i).get('hkc212');
			saveData[j].hkc213=benefitListStore.data.itemAt(i).get('hkc213');
			saveData[j].hkc214=benefitListStore.data.itemAt(i).get('hkc214');
			saveData[j].hkc215=benefitListStore.data.itemAt(i).get('hkc215');
			saveData[j].hkc216=benefitListStore.data.itemAt(i).get('hkc216');
			saveData[j].hkc199=benefitListStore.data.itemAt(i).get('hkc199');
	  		j++;	
	  	
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
 		// odin.alert(gridJsonStr);
        document.all.saveData.value = gridJsonStr;
        var date = new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);	
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var hh=date.getHours(); 
		var mi=date.getMinutes();
		var ss=date.getSeconds();     
		document.all.addTime.value=date.getFullYear()+"-"+(mm)+"-"+(dd)+" "+hh+":"+mi+":"+ss;
	 	odin.submit(InterfaceDataImportForm1,saveSucc,null);
	
}

function saveSucc(){
	alert("保存成功");
	odin.reset();
}


function checkSucc(response){
	var batchinsListStore = Ext.getCmp("grid").store;
	var rs = new Array();
    var rs1 = new Array();
    	
    var j=0;
    var k=0;
   // alert(response.data.length)
  	for(i=0;i<response.data.length;i++){
//  	alert(response.data[i].flag);
  		if(response.data[i].flag=='1'){
  			//alert(response.data[i]);
  			rs[j] = new Ext.data.Record(response.data[i]);
  			j++;
  		}
    }
	//batchinsListStore.removeAll();
  	batchinsListStore.add(rs);

}
function excuteBank(){//16
	//alert(1);
	var gridData=readExcel("30");
	var listData=new Array();
	//alert(gridData);
    if(gridData!=null){
	  	for(var i=1;i<gridData.length;i++){
	  		listData[i-1]={}; 
            listData[i-1].eab009=gridData[i][0];
			listData[i-1].eab030=gridData[i][1];
			listData[i-1].aac003s=gridData[i][2];
			listData[i-1].aae135s=gridData[i][3];
			listData[i-1].hkc142=gridData[i][4];
			listData[i-1].aac003=gridData[i][5];
			listData[i-1].aae135=gridData[i][6];
			listData[i-1].date=gridData[i][7];
			listData[i-1].aac001=gridData[i][8];
			listData[i-1].hkc001=gridData[i][9];
			listData[i-1].hkc201=gridData[i][10];
			listData[i-1].hkc202=gridData[i][11];
			listData[i-1].hkc203=gridData[i][12];
			listData[i-1].hkc204=gridData[i][13];
			listData[i-1].hkc205=gridData[i][14];
			listData[i-1].hkc206=gridData[i][15];
			listData[i-1].hkc207=gridData[i][16];
			listData[i-1].hkc208=gridData[i][17];
			listData[i-1].hkc209=gridData[i][18];
			listData[i-1].hkc210=gridData[i][19];
			listData[i-1].hkc211=gridData[i][20];
			listData[i-1].hkc212=gridData[i][21];
			listData[i-1].hkc213=gridData[i][22];
			listData[i-1].hkc214=gridData[i][23];
			listData[i-1].hkc215=gridData[i][24];
			listData[i-1].hkc216=gridData[i][25];
			listData[i-1].hkc199="6";//银行
	  	}		  		
		var queryData = Ext.util.JSON.encode(listData);
		//alert(queryData);
		checkAccountInfoIsRight(queryData,checkSucc,null);
	}
}
function excuteHousing(){//13
	//alert(1);
	var upfile2 = document.all.upfile2.value;
	var gridData=readExcel2(upfile2,"30");
	var listData=new Array();
	//alert(gridData);
    if(gridData!=null){
	  	for(var i=1;i<gridData.length;i++){
	  		listData[i-1]={}; 
            listData[i-1].eab009=gridData[i][0];
			listData[i-1].eab030=gridData[i][1];
			listData[i-1].aac003s=gridData[i][2];
			listData[i-1].aae135s=gridData[i][3];
			listData[i-1].hkc142=gridData[i][4];
			listData[i-1].aac003=gridData[i][5];
			listData[i-1].aae135=gridData[i][6];
			listData[i-1].date=gridData[i][7];
			listData[i-1].aac001=gridData[i][8];
			listData[i-1].hkc001=gridData[i][9];
			listData[i-1].hkc201=gridData[i][10];
			listData[i-1].hkc202=gridData[i][11];
			listData[i-1].hkc203=gridData[i][12];
			listData[i-1].hkc204=gridData[i][13];
			listData[i-1].hkc205=gridData[i][14];
			listData[i-1].hkc206=gridData[i][15];
			listData[i-1].hkc207=gridData[i][16];
			listData[i-1].hkc208=gridData[i][17];
			listData[i-1].hkc209=gridData[i][18];
			listData[i-1].hkc210=gridData[i][19];
			listData[i-1].hkc211=gridData[i][20];
			listData[i-1].hkc212=gridData[i][21];
			listData[i-1].hkc213=gridData[i][22];
			listData[i-1].hkc214=gridData[i][23];
			listData[i-1].hkc215=gridData[i][24];
			listData[i-1].hkc216=gridData[i][25];
			listData[i-1].hkc199="3";//房管局
	  	}		  		
		var queryData = Ext.util.JSON.encode(listData);
		//alert(queryData);
		checkAccountInfoIsRight(queryData,checkSucc,null);
	}
}
function excuteCar(){//24
	var upfile3 = document.all.upfile3.value;
	var gridData=readExcel2(upfile3,"30");
	var listData=new Array();
    if(gridData!=null){
	  	for(var i=1;i<gridData.length;i++){
	  		listData[i-1]={}; 
            listData[i-1].eab009=gridData[i][0];
			listData[i-1].eab030=gridData[i][1];
			listData[i-1].aac003s=gridData[i][2];
			listData[i-1].aae135s=gridData[i][3];
			listData[i-1].hkc142=gridData[i][4];
			listData[i-1].aac003=gridData[i][5];
			listData[i-1].aae135=gridData[i][6];
			listData[i-1].date=gridData[i][7];
			listData[i-1].aac001=gridData[i][8];
			listData[i-1].hkc001=gridData[i][9];
			listData[i-1].hkc201=gridData[i][10];
			listData[i-1].hkc202=gridData[i][11];
			listData[i-1].hkc203=gridData[i][12];
			listData[i-1].hkc204=gridData[i][13];
			listData[i-1].hkc205=gridData[i][14];
			listData[i-1].hkc206=gridData[i][15];
			listData[i-1].hkc207=gridData[i][16];
			listData[i-1].hkc208=gridData[i][17];
			listData[i-1].hkc209=gridData[i][18];
			listData[i-1].hkc210=gridData[i][19];
			listData[i-1].hkc211=gridData[i][20];
			listData[i-1].hkc212=gridData[i][21];
			listData[i-1].hkc213=gridData[i][22];
			listData[i-1].hkc214=gridData[i][23];
			listData[i-1].hkc215=gridData[i][24];
			listData[i-1].hkc216=gridData[i][25];
			listData[i-1].hkc199="2";//房管局

	  	}		  		
		var queryData = Ext.util.JSON.encode(listData);
		//alert(queryData);
		checkAccountInfoIsRight(queryData,checkSucc,null);
	}
}
function excuteLandTax(){//21
	var upfile4 = document.all.upfile4.value;
	var gridData=readExcel2(upfile4,"30");
	var listData=new Array();
    if(gridData!=null){
	  	for(var i=1;i<gridData.length;i++){
	  		listData[i-1]={}; 
            listData[i-1].eab009=gridData[i][0];
			listData[i-1].eab030=gridData[i][1];
			listData[i-1].aac003s=gridData[i][2];
			listData[i-1].aae135s=gridData[i][3];
			listData[i-1].hkc142=gridData[i][4];
			listData[i-1].aac003=gridData[i][5];
			listData[i-1].aae135=gridData[i][6];
			listData[i-1].date=gridData[i][7];
			listData[i-1].aac001=gridData[i][8];
			listData[i-1].hkc001=gridData[i][9];
			listData[i-1].hkc201=gridData[i][10];
			listData[i-1].hkc202=gridData[i][11];
			listData[i-1].hkc203=gridData[i][12];
			listData[i-1].hkc204=gridData[i][13];
			listData[i-1].hkc205=gridData[i][14];
			listData[i-1].hkc206=gridData[i][15];
			listData[i-1].hkc207=gridData[i][16];
			listData[i-1].hkc208=gridData[i][17];
			listData[i-1].hkc209=gridData[i][18];
			listData[i-1].hkc210=gridData[i][19];
			listData[i-1].hkc211=gridData[i][20];
			listData[i-1].hkc212=gridData[i][21];
			listData[i-1].hkc213=gridData[i][22];
			listData[i-1].hkc214=gridData[i][23];
			listData[i-1].hkc215=gridData[i][24];
			listData[i-1].hkc216=gridData[i][25];
			listData[i-1].hkc199="7";//地税

	  	}		  		
		var queryData = Ext.util.JSON.encode(listData);
		checkAccountInfoIsRight(queryData,checkSucc,null);
	}
}

