var sqlStr="";  
function query(){
//	odin.onPersonCleared();
//	doReset();
	intelligentSearch_clear();
	sqlStr="1=1";
	var sql="select distinct t.aaa100, t.aaa102 from "+
			"(select * from aa10 where aaa100 In ('AAB301', 'EAB009', 'EAB030') and aae100 = '1') t "+
 			"start with t.aaa102 In (Select areaid From Sysuserarearef Where userid = '"+userid+"') "+
			"connect by t.aaa102 = t.aaa105";
	var params = {};
	params.querySQL = sql;
	params.sqlType = "SQL";
	odin.commonQuery(params,areaSucc,areaFail,null);
}

function areaSucc(rs){
	for(var i=0;i<rs.data.data.length;i++){  
		if(rs.data.data[i].aaa100=="AAB301"){
			sqlStr=sqlStr+" or a.aab301='"+rs.data.data[i].aaa102+"'";
		}else if(rs.data.data[i].aaa100=="EAB009"){
			sqlStr=sqlStr+" or a.eab009='"+rs.data.data[i].aaa102+"'";
		}else if(rs.data.data[i].aaa100=="EAB030"){
			sqlStr=sqlStr+" or a.eab030='"+rs.data.data[i].aaa102+"'";
		}else{
			null;
		}
	}
	sqlStr=" and ("+sqlStr+")";
	addArea(sqlStr);
}
function areaFail(rs){
	odin.showErrorMessage(rs.mainMessage);
}
function addArea(sqlStr){
	var sql="select '打印:print1' aaa,a.aac001 aac001u,a.hkc001 hkc001u,b.aac003 aac003u,b.aae135 aae135u,d.hkc323,d.hkc324 " +
			"from hkc1 a, ac01 b, hkcp d where a.hkc001 = d.hkc001 and a.aac001 = b.aac001 " +
			"and a.aae100 = '1' and d.hkc325 = '1' and d.hkc323 = '0'"+sqlStr;
//	odin.alert(sql);
    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	
}
function print1(){
	var grid=Ext.getCmp("grid");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	var hkc001=record.get("hkc001u");
	var aac001=record.get("aac001u"); 
	var aac003=record.get("aac003u");
	var aae135=record.get("aae135u");
	document.all.aac001.value=aac001;
	document.all.aac003.value=aac003;
	document.all.aae135.value=aae135;
	odin.billPrint("JX04010105",""," hkc001 "+hkc001+" aac003 "+aac003,true);
	printLog(hkc001);
}

function printall(){
	var benefitListStore=Ext.getCmp("grid").store;
	if(benefitListStore==null||benefitListStore.data==null||benefitListStore.data.length<=0){
		alert("不存在打印数据！");
		return false;
	}
	var saveData = new Array(); 
 	var j=0;   
 	var hkc001="";
 	var aac003="";
	for(var i=0;i<benefitListStore.data.length;i++){
		if(benefitListStore.data.itemAt(i).get('check')==true){  
			hkc001=hkc001+benefitListStore.data.itemAt(i).get('hkc001u')+",";
			if(j==0){
				aac003=benefitListStore.data.itemAt(i).get('aac003u');
			}
	  		j++;
		}
			
	}	
	if(parseInt(j)<=0){
		alert("不存在打印数据！")
		return false;
	}
	hkc001=hkc001.substr(0,hkc001.length-1);
	//alert(hkc001);
	document.all.aac003.value=aac003;
	odin.billPrint("JX04010105",""," hkc001 "+hkc001+" aac003 "+aac003,true);
	printLog(hkc001);
}

function changeToUrl(value, params, record,rowIndex,colIndex,ds){
	   //document.all.rowIndex.value=rowIndex;
	   //document.all.colIndex.value=colIndex;
	   if(value!=""&&value!=null){
	      if(value.indexOf("|")>-1){
	          var arrUrl = value.split("|");
	          var strUrl ="";
	          for(var i = 0; i < arrUrl.length; i++){
	          	   
	               if(arrUrl[i].indexOf(":")>-1){
	                    var arrEvent = arrUrl[i].split(":"); 
	                    var a=arrEvent[1];     
	                    if(i==0){                       
	                       strUrl ="<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }else{
	                       strUrl = strUrl +"/"+ "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }   
	               }
	          } 
	          return strUrl;
	      }else{
	      	 if(value.indexOf(":")>-1){
		      	  var arrEvent = value.split(":");
		          return "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	      	 }
	      }
	   }   
}

function doSelect(record){
	var aac001=record.aac001;
	var sql="select '打印:print1' aaa,a.aac001 aac001u,a.hkc001 hkc001u,b.aac003 aac003u,b.aae135 aae135u,d.hkc323,d.hkc324 " +
			"from hkc1 a, ac01 b, hkcp d where a.hkc001 = d.hkc001 and a.aac001 = b.aac001 " +
			"and a.aae100 = '1' and d.hkc325 = '1' "+sqlStr+
			" and b.aac001="+aac001;
//	odin.alert(sql);
    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
}
function doReset(){
	null;
}
function printLog(hkc001){
//	updatePrintLog(hkc001,plSucc,null);
	document.all.hkc001.value=hkc001;
	odin.submit(LowGuaranteePrintForm,saveSucc,saveFail);
}
function plSucc(){
//	alert("打印成功!");
}
function saveSucc(){
	alert("打印成功!");
	odin.reset();
}
function saveFail(){
	alert("打印失败!");
}

