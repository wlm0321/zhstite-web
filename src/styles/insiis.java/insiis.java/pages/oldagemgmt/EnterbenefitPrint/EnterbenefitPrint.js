function save(){}
function clear(){}
function setinfo(response){

}
function eab009Change(){
		var eab009 = document.all.eab009.value;
		if(eab009 == null || eab009 == ""){
    		return; 
    	}
		filter="aaa105='"+eab009+"'";
		odin.loadDataForSelectStore('eab030','EAB030',null,filter);
		odin.setSelectValue("eab030","");
	}
function compute(){}
function query(){}

function selePrint(){

}
function select1(response){
	document.all.aac001f.value=response.aac001;
	setValue();
}
function setValue(){
	var aac001=document.all.aac001f.value;
	var aae002a=(document.all.aae002a.value).replace(/-/g,"").substring(0,6);
	var aae002b=(document.all.aae002b.value).replace(/-/g,"").substring(0,6);
	var eie001=document.all.eie001f.value;
	var eab009=document.all.eab009.value;
	var eab030=document.all.eab030.value;
	var sql1="select rownum nump,a.aac001,a.aae135,a.aac003,a.eac001,a.aac004,b.aic161,to_char(b.aic162,'yyyymmdd') aic162,b.eac062,b.eac063,b.eic071,b.eic072,b.aae002,b.eic020,b.eie001,b.aaz002,b.eic081,b.eac304 from ac01 a,ic09 b,ac72 c,ae02 d where a.aac001=b.aac001 and b.aae140='10'";
		sql1=sql1+" and b.aaz002=d.aaz002 and aae016='1' and b.aaz308=c.aaz308 and b.aaz308 = (select max(aaz308) from ic09 c where c.aac001=b.aac001 and b.aae140='10' group by aac001 )";
	if(aac001!=null&&aac001!=''&&aac001!='undefined')
		sql1=sql1+' and b.aac001='+aac001;
	if(aae002a!=null&&aae002a!=''&&aae002a!='undefined')
		sql1=sql1+' and b.aae002>='+aae002a;
	if(aae002b!=null&&aae002b!=''&&aae002b!='undefined')
		sql1=sql1+' and b.aae002<='+aae002b;
	if(eie001!=null&&eie001!=''&&eie001!='undefined')
		sql1=sql1+" and b.eie001='"+eie001+"'";
	if(eab030!=null&&eab030!=''&&eab030!='undefined')
		sql1=sql1+" and c.eab030='"+eab030+"'";
	if(eab009!=null&&eab009!=''&&eab009!='undefined')
		sql1=sql1+" and c.eab009='"+eab009+"'";
//	testPrint();
//odin.alert(sql1);
	odin.loadPageGridWithQueryParams("list1",{querySQL:sql1,sqlType:"SQL"});
	
}

function opsenoToRollbackUrl(nump){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='打印' onclick='print("+nump+")'/>"
}
function print(nump){
	var aa=odin.ext.getCmp('list1').store.data.itemAt(nump-1);
	setPrint(aa.get("aac001"),aa.get("eie001"),aa.get("aaz002"),aa.get("aic162"),aa.get("eic071"),aa.get("eic020"),aa.get("eic072"),aa.get("eic081"),aa.get("eic304"));
}
function setPrint(aac001,eie001,aaz002,aic162,eic071,eic020,eic072,eic081,eic304){
	if(eie001!=null && eie001=='1'){ alert("预发人员不打印");}
	else{

		if(eic081=="04"||eic081=="01"||eic081=="02"||eic081=="03"||eic081=="06"||eic081=="07"||eic081=="05"||eic081=="08"){
			if(eic081=='07'){
							if(confirm("是否打印“221农婚报表”")){

								odin.billPrint("JX02010245",""," YWRZID "+aaz002+" RYNM  "+aac001,true);

											}
			}else if(eic081=='02'||eic081=='03'||eic081=='01'||eic081=='04'){
								if(confirm("是否打印嘉兴市解决未参保集体企业退休人员及相关人员养老保障等问题人员的待遇核定表？")){			
								if(eic081=='02'){//本省退伍军人
			
									odin.billPrint("JX02010245",""," YWRZID "+aaz002+" RYNM  "+aac001,true);	
									}
								if(eic081=='03'){//本省下乡知青
					
									odin.billPrint("JX02010245",""," YWRZID "+aaz002+" RYNM  "+aac001,true);	
												}
								if(eic081=='01' || eic081=='04'){//未参保
				
								odin.billPrint("JX02010245",""," YWRZID "+aaz002+" RYNM  "+aac001,true);
									} 	
									}
			}else{
					
					odin.billPrint("JX02010245",""," YWRZID "+aaz002+" RYNM  "+aac001,true);}
		}else if(eic072 != null && eic072=='2'){//双缴双保
					if(eic020!=null &&  eic020>0){//被征地
						if(aic162!=null && aic162<2006){//06年前
						
							odin.billPrint("JX02010216","","YWRZID "+aaz002+" RYID "+aac001,true,1);
						}else if(aic162!=null && aic162>2010){//10年后
							if(eic071!=null &&  eic071=='1'){//低保	
							
								odin.billPrint("JX02010204","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}else{//纯被征地
						
								odin.billPrint("JX02010202","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}		
						}else{//06年后、10年前
							if(eic071!=null && eic071=='1'){//低保
						
								odin.billPrint("JX02010217","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}else{//纯被征地	
								
								odin.billPrint("JX02010218","","YWRZID "+aaz002+" RYNM "+aac001,true,1);						
							}
						}
					}else{//企业
						if(aic162!=null && aic162<2006){//06年前		
							
							odin.billPrint("JX02010219","","YWRZID "+aaz002+" RYNM "+aac001,true,1);						
						}else if(aic162!=null &&  aic162==2006){//06年
					
							odin.billPrint("JX02010220","","YWRZID "+aaz002+" RYNM "+aac001,true,1);							
						}else if(aic162!=null && aic162>2010){//10年后
							if(eic071!=null &&  eic071=='1'){//低保	
							
								odin.billPrint("JX02010231","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}else{//纯企业
						
								odin.billPrint("JX02010247","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}	
						}else{//06年后、10年前
							if(eic071!=null &&  eic071=='1'){//低保	
							
								odin.billPrint("JX02010221","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}else{//纯企业
					
								odin.billPrint("JX02010222","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}
						}				
					}
				}else {
				if(eic020!=null &&  eic020>0){//被征地
						if(aic162!=null && aic162<2006){//06年前
				
							odin.billPrint("JX02010216","","YWRZID "+aaz002+" RYID "+aac001,true,1);
						}else if(aic162!=null && aic162>2010){//10年后
							if(eic071!=null &&  eic071=='1'){//低保	
					
								odin.billPrint("JX02010207","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}else{//纯被征地
					
								odin.billPrint("JX02010244","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}		
						}else{//06年后、10年前
							if(eic071!=null && eic071=='1'){//低保
					
								odin.billPrint("JX02010223","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}else{//纯被征地		
				
								odin.billPrint("JX02010224","","YWRZID "+aaz002+" RYNM "+aac001,true,1);						
							}
						}
					}else{//企业
						if(aic162!=null && aic162<2006){//06年前	
								
							odin.billPrint("JX02010219","","YWRZID "+aaz002+" RYNM "+aac001,true,1);						
						}else if(aic162!=null && aic162==2006){//06年
					
							odin.billPrint("JX02010225","","YWRZID "+aaz002+" RYNM "+aac001,true,1);		
						}else if(aic162!=null && aic162>2010){//10年后
							if(eic071!=null &&  eic071=='1'){//低保	
					
								odin.billPrint("JX02010209","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}else{//纯企业
				
								odin.billPrint("JX02010246","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}		
						}else{//06年后、10年前
							if(eic071!=null &&  eic071=='1'){//低保	
						
								odin.billPrint("JX02010227","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}else{//纯企业
					
								odin.billPrint("JX02010226","","YWRZID "+aaz002+" RYNM "+aac001,true,1);
							}
						}				
					}			
				}
			}
	}
function selePrint(){
	var gridItemStore=Ext.getCmp("list1").store;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')){
 			nump=gridItemStore.data.itemAt(i).get('nump');
 			print(nump);}
		}
}
function seleAll(){
	var gridItemStore=Ext.getCmp("list1").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list1').store.data.itemAt(i).set('isselect',true);
			}
			}
}

