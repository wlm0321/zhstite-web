function query(){
	var filter="(select username from sysuser where userid in (Select distinct a.userid From Sysuserarearef a,"
               + "(select t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301','EAB009','EAB030') "
               + " and aae100 = '1' ) t start with  t.aaa102 In " 
               + "(Select areaid From Sysuserarearef Where " 
               + " userid ='"+userid+"')"
               + " connect by prior t.aaa102 = t.aaa105) b "
               + " where a.aaa100=b.aaa100 and a.areaid=b.aaa102))";
//	var sql="select '打印:print1' aaa,a.aac001,a.hkc001,b.aac003,b.aae135,a.opseno,a.functionid,a.title,a.aae011,to_char(a.aae217,'yyyy-mm-dd') aae217,a.aae012" +
//			" from hk25 a,ac01 b,hk01 c where a.aac001=b.aac001 and a.hkc001=c.hkc001 and a.hkc313='0' and a.hkc312='1' and functionid='6d08b47e354ade2512c25bd46888017c'" +
//			" and a.aae011 in "+filter+
//			" and not exists(select 1 from hk25 where hkc001=a.hkc001 and hkc313='1') ";
//		
 var sql="select  m.aaa, m.aac001, m.hkc001,m.hkc009, m.aac003, m.aae135, m.opseno, m.functionid, m.title, m.aae217,  m.aae012," +
			" m.aae011 from (select '打印:print1' aaa,  a.aac001, a.hkc001, c.hkc009,  b.aac003, b.aae135, a.opseno, a.functionid," +
			"  a.title, to_char(a.aae217, 'yyyy-mm-dd') aae217,  (select aae012 from hk25 where functionid = '2e0968b5f07a3dd12571bb3238b414fb'" +
			" and hkc001 = a.hkc001 ) aae012, a.aae011 from hk25 a, ac01 b, hk01 c where " +
			" a.aac001 = b.aac001 and a.hkc001 = c.hkc001 and a.hkc313 = '0' and a.hkc312 = '1' and (functionid = " +
			"'6d08b47e354ade2512c25bd46888017c' or functionid= '2e0968b5f07a3dd12571bb3238b414fb' )) m,hk25 n   where m.hkc001=n.hkc001 and n.functionid='58a58c619cb49c2e657e2797fe1fce18'" +
			" and n.aae011 in "+filter; 	
//			odin.alert(sql);
    odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	
}
function print1(){
	var grid=Ext.getCmp("grid");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	var hkc001=record.get("hkc001");
	var aac003=record.get("aac003");
	//var aac001=record.get("aac001");
	var aac001=record.get("aac001");
	var aae135=record.get("aae135");
	var hkc009=record.get("hkc009");
	document.all.aac001.value=aac001;
	document.all.hkc001.value=hkc001;
	document.all.aac003.value=aac003;
	document.all.aae135.value=aae135;
	//document.all.hkc009.value=hkc009;
	if(hkc009 == '1'||hkc009 == '2'||hkc009 == '3'||hkc009 == '4'){
		odin.billPrint("JX04010113",""," hkc001 "+hkc001+" aac003 "+aac003,true);
	}else{
		odin.billPrint("JX04010107",""," hkc001 "+hkc001+" aac003 "+aac003,true);
	}
	odin.submit(PrintGsForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("打印完成！");
}
 
function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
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
			hkc001=hkc001+benefitListStore.data.itemAt(i).get('hkc001')+",";
			var hkc009=benefitListStore.data.itemAt(i).get('hkc009');
			if(j==0){
				aac003=benefitListStore.data.itemAt(i).get('aac003');
			}
	  		j++;
		}
			
	}	
	if(parseInt(j)<=0){
		alert("不存在打印数据！");
		return false;
	}
	hkc001=hkc001.substr(0,hkc001.length-1);
	//alert(hkc001);
	//alert(hkce50);
	if(hkc009 == '1'||hkc009 == '2'||hkc009 == '3'||hkc009 == '4'){
		odin.billPrint("JX04010113",""," hkc001 "+hkc001+" aac003 "+aac003,true);
	}else{
		odin.billPrint("JX04010107",""," hkc001 "+hkc001+" aac003 "+aac003,true);
	}
	//odin.billPrint("JX04010107",""," hkc001 "+hkc001+" aac003 "+aac003,true);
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
	                    if(i==0){                       
	                       strUrl ="<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }else{
	                       strUrl = strUrl +"/"+ "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }   
	               }
	          }
	          //alert(strUrl);
	          return strUrl;
	      }else{
	      	 if(value.indexOf(":")>-1){
		      	  var arrEvent = value.split(":");    
		          return "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	      	 }
	      }
	   }   
}

