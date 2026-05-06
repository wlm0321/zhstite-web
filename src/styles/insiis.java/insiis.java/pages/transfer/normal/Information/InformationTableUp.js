function select1(response){
	document.all.aac003.value=response.aac003;
	document.all.aac002.value=response.aae135;
	odin.setSelectValue("aac004",response.aac004);
	document.all.aac001.value=response.eac001;	
	 
	document.all.eac001.value=response.aac001;
	document.all.aae035f.value=SysParam.sysdate.format('Y-m-d');
	changeaae035();
	document.all.aae036f.value=SysParam.sysdate.format('Y-m-d');
	changeaae036();
	checkIc03(response.aac001,checkIc03Secc,null);
	document.all.eac001_s.value=response.eac001;
//	setgrid2();
//	seleInfo(response.aac001,seleInfoSucc,null)
}
function checkIc03Secc(response){
	setgrid2();
}
function setgrid2(){
 	var aac002=document.all.aac002.value;
 	if(document.all.lxhlx.value=='T01021'||document.all.lxhlx.value=='T05021'){
 	var sql="select  a.aaz341 aaz341d,a.aab301 aab301d,a.aab299 aab299d,a.aae270 aae270d,a.aae140 aae140d,a.aac001 aac001d,"+
 	"a.aac003 aac003d,a.aac004 aac004d,a.aac002 aac002d,a.aae009 aae009d,a.aac155 aac155d,a.aac078 aac078d,a.aae006 aae006d,"+
 	"a.aae007 aae007d,a.aae005 aae005d,a.aae011 aae011d,a.aae036 aae036d,a.aae013 aae013d  from Bpt_ic89 a where (a.lxhlx2='T0101'"+
 	" or a.lxhlx2='T0501')";
 	if(aac002!=null&&aac002!=''){
 		sql=sql+" and a.aac002='"+aac002+"'";
 	}
 //	odin.alert(sql);
 	odin.loadPageGridWithQueryParams("list2",{querySQL:sql,sqlType:"SQL"});
 	}
 	if(document.all.lxhlx.value=='T04031'){
 	var sql="select  a.aaz341 aaz341d,a.aab301 aab301d,a.aab299 aab299d,a.aae270 aae270d,'10' aae140d,a.aac001 aac001d,"+
 	"a.aac003 aac003d,a.aac004 aac004d,a.aac002 aac002d,a.aae009 aae009d,a.aac155 aac155d,a.aac078 aac078d,"+
 	"a.aae005 aae005d,a.aae011 aae011d,a.aae036 aae036d,a.aae013 aae013d  from Bpt_ic94 a where a.lxhlx2='T0401'";
 	if(aac002!=null&&aac002!=''){
 		sql=sql+" and a.aac002='"+aac002+"'";
 	}
 	odin.loadPageGridWithQueryParams("list2",{querySQL:sql,sqlType:"SQL"});
 	odin.setSelectValue("aae473","2"); 	 
 	}
 	jiexi();
}
function jiexi(){
	var eac071=document.all.eac071.value;
 	var tip="是否对给人员进行结息，结息类型";
 	if(eac071=="3") tip=tip+"省外转出";
 	if(eac071=="2") tip=tip+"省内转出";
 	tip=tip+",结息时间为";
 	var aae035f=document.all.aae035f.value;
 	tip=tip+aae035f;
 	odin.confirm(tip,jiexi2,"提示");
}
function jiexi2(btn){
	if(btn=="ok"){
	var aac001=document.all.eac001.value;
	var aae035=document.all.aae035.value;
	var eac071=document.all.eac071.value;
	var eac040;
	if(eac071=="3") eac040="6";
	if(eac071=="2") eac040="3";
	calculatertOldAgeAccount(aac001,aae035,eac040,jiexi2Succ,null);}
}
function jiexi2Succ(){
}
function setInfo(grid,rowIndex,event){
	var gridItemStore=Ext.getCmp("list2").store;
	for(var i=0;i<gridItemStore.data.length;i++){
		odin.ext.getCmp('list2').store.data.itemAt(i).set('isselect',false);
		}
	var aa= odin.ext.getCmp('list2').store.data.itemAt(rowIndex);
	aa.set('isselect',true);
	seleInfo(aa.get("aae270d"),aa.get("aac002d"),seleInfoSucc,null);
	document.all.aae013.value="嘉兴";//备注
	document.all.aac002.value=aa.get("aac002d");
	document.all.aac077.value=aa.get("aae009d");//对方社保机构名称
	document.all.aac076.value=aa.get("aae006d");//对方社保机构地址
	document.all.eac073.value=aa.get("aae009d");//对方开户名
	document.all.aac080.value=aa.get("aac155d");//对方开户银行名称
	document.all.aac078.value=aa.get("aac078d");//对方银行帐号
	document.all.aae004.value=aa.get("aae011d");//收件人
	document.all.aac079.value=aa.get("aae007d");//对方邮编
	document.all.aac076.value=aa.get("aae006d");//对方社保机构地址
	
//	seleInfo(aa.get("aae270d"),aa.get("aac002d"),seleInfoSucc,null);
}

function time(){
	var data=SysParam.opym;
	document.all.aae035f.value=SysParam.sysdate.format('Y-m-d');
	changeaae035();
	document.all.aae036f.value=SysParam.sysdate.format('Y-m-d');
	changeaae036();
//	document.all.systimes.value=SysParam.sysdate.format('Y-m-d');
}

function seleInfoSucc(response){
	var AlertQueryLst=response.data;
	var gridItemStore=Ext.getCmp("list1").store;
	document.all.aic084.value=AlertQueryLst[0].aic084;
	document.all.aaz341b.value=AlertQueryLst[0].aaz341f;
	odin.setSelectValue("aab299",AlertQueryLst[0].aab299);
	odin.setSelectValue("aab301",AlertQueryLst[0].aab301);
//	document.all.aab299.value=AlertQueryLst[0].aab299;
//	document.all.aab301.value=AlertQueryLst[0].aab301;
	document.all.aae270.value=AlertQueryLst[0].aae270;
	document.all.aae405.value=AlertQueryLst[0].aae405;
//	document.all.aae140.value=AlertQueryLst[0].aae140;
	odin.setSelectValue("aae140",AlertQueryLst[0].aae140);
	document.all.aac006f.value=AlertQueryLst[0].aac006;
	document.all.aac006.value=AlertQueryLst[0].aac006;
	document.all.aac010.value=AlertQueryLst[0].aac010;
	document.all.aae011.value=AlertQueryLst[0].aae011;
	document.all.aab004.value=AlertQueryLst[0].aab004;
	var itemData = new Array(AlertQueryLst.length);	
	for(var i=0;i<AlertQueryLst.length;i++){
	itemData[i] = new Ext.data.Record({});
	itemData[i].data.isselect=true;
	itemData[i].data.aaz341f = AlertQueryLst[i].aaz341f;
	itemData[i].data.aac001f = document.all.aac001.value;
	itemData[i].data.aab301f = AlertQueryLst[i].aab301;
	itemData[i].data.aab299f = AlertQueryLst[i].aab299;
	itemData[i].data.aab300f = AlertQueryLst[i].aab300;
	itemData[i].data.aae001f = AlertQueryLst[i].aae001;
	itemData[i].data.aae041f = AlertQueryLst[i].aae041;
	itemData[i].data.aae042f = AlertQueryLst[i].aae042;
	itemData[i].data.aaa043f = AlertQueryLst[i].aaa043;
	itemData[i].data.aae202f = AlertQueryLst[i].aae202;
	itemData[i].data.aae180f = AlertQueryLst[i].aae180.toFixed(2);
	itemData[i].data.aaa042f = AlertQueryLst[i].aaa042.toFixed(4);
	itemData[i].data.aaa041f = AlertQueryLst[i].aaa041.toFixed(4);
	itemData[i].data.aae381f = AlertQueryLst[i].aae381.toFixed(2);
	itemData[i].data.aae264f = AlertQueryLst[i].aae264.toFixed(2);
	itemData[i].data.aae269f = AlertQueryLst[i].aae269.toFixed(2);
	itemData[i].data.aae265f = AlertQueryLst[i].aae265.toFixed(2);
	itemData[i].data.aae382f = AlertQueryLst[i].aae382.toFixed(2);
	itemData[i].data.aae273f = AlertQueryLst[i].aae273.toFixed(2);
	itemData[i].data.aae013f = AlertQueryLst[i].aae013;

	}
	gridItemStore.removeAll();
	gridItemStore.add(itemData);
	setValue();
}
function doAdd(){	

	var gridItemStore=Ext.getCmp("list1").store;
	var AlertQueryLst=gridItemStore.data;
	var itemData = new Array(AlertQueryLst.length+1);	
	for(var i=0;i<AlertQueryLst.length+1;i++){
		itemData[i] = new Ext.data.Record({});
		if(i!=AlertQueryLst.length){
		aa=gridItemStore.data.itemAt(i);
		itemData[i].data.isselect= aa.get("isselect"); 
		itemData[i].data.aaz341f = aa.get("aaz341f");
		itemData[i].data.aac001f = aa.get("aac001f");
		itemData[i].data.aab301f = aa.get("aab301f");
		itemData[i].data.aab299f = aa.get("aab299f");
		itemData[i].data.aab300f = aa.get("aab300f");
		itemData[i].data.aae001f = aa.get("aae001f");
		itemData[i].data.aae041f = aa.get("aae041f");
		itemData[i].data.aae042f = aa.get("aae042f");
		itemData[i].data.aaa043f = aa.get("aaa043f");
		itemData[i].data.aae202f = aa.get("aae202f");
		itemData[i].data.aae180f = aa.get("aae180f");
		itemData[i].data.aaa042f = aa.get("aaa042f");
		itemData[i].data.aaa041f = aa.get("aaa041f");
		itemData[i].data.aae381f = aa.get("aae381f");
		itemData[i].data.aae264f = aa.get("aae264f");
		itemData[i].data.aae269f = aa.get("aae269f");
		itemData[i].data.aae265f = aa.get("aae265f");
		itemData[i].data.aae382f = aa.get("aae382f");
		itemData[i].data.aae273f = aa.get("aae273f");
		itemData[i].data.aae013f = aa.get("aae013f");}
	else{
		itemData[i].data.isselect= true;
		if(AlertQueryLst.length>0){
		aa=gridItemStore.data.itemAt(i-1);
		itemData[i].data.aaz341f = aa.get("aaz341f");
		itemData[i].data.aac001f = aa.get("aac001f");
		itemData[i].data.aab301f = aa.get("aab301f");
		itemData[i].data.aab299f = aa.get("aab299f");
		itemData[i].data.aab300f = aa.get("aab300f");
		}else{
		itemData[i].data.aaz341f = "请编辑";
		itemData[i].data.aac001f = "请编辑";
		itemData[i].data.aab301f = "请编辑";
		itemData[i].data.aab299f = "请编辑";
		itemData[i].data.aab300f = "请编辑";
		}
		itemData[i].data.aae001f = "请编辑";
		itemData[i].data.aae041f = "请编辑";
		itemData[i].data.aae042f = "请编辑";
		itemData[i].data.aaa043f = "请编辑";
		itemData[i].data.aae202f = "请编辑";
		itemData[i].data.aae180f = "请编辑";
		itemData[i].data.aaa042f = "请编辑";
		itemData[i].data.aaa041f = "请编辑";
		itemData[i].data.aae381f = "请编辑";
		itemData[i].data.aae264f = "请编辑";
		itemData[i].data.aae269f = "请编辑";
		itemData[i].data.aae265f = "请编辑";
		itemData[i].data.aae382f = "请编辑";
		itemData[i].data.aae273f = "请编辑";
		itemData[i].data.aae013f = "请编辑";
	}}
	gridItemStore.removeAll();
	gridItemStore.add(itemData);
	setValue();
}
function setValue(){
	
	var gridItemStore=Ext.getCmp("list1").store;
	var aae030=0;
	var aae031='0';
	var aae201=0;
	var aic093=0;
	var aic089=0;
	var aic082=0;
	var aic083=0;
	var aic084=0;
	var aic102=0;
	var aic089d=0;
	var aae001max=0;
	var aae001min=5000;
	var aae042=0;
	var aae473=document.all.aae473.value;
	var aae035=document.all.aae035.value.substring(0,4);//辅助计入调转当年计入个人账户本金金额标志
	count=0;
	count2=0;
	var date=new Date;
    var year=date.getFullYear(); 
    var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		var aa=gridItemStore.data.itemAt(i);		
		if(aa.get("isselect")==true){	
			
			var bb=gridItemStore.data.itemAt(gridItemStore.data.length-j-1);
			if(bb.get("aae202f")!='0'&&aae031=='0') {//判断缴费月数本地终止缴费时间
				aae031=bb.get("aae042f");
				count2=gridItemStore.data.length-j-1;
				aae001max=bb.get("aae001f");//找出最后一条的年份
			}
				
		    if(aa.get("aae001f")-0==aae035){ 
		    	if(aa.get("aae042f")-0>aae042-0){		
		    	aae042=aa.get("aae042f");
		    	
					}
					aic082=parseFloat(aic082)+parseFloat(aa.get("aae381f"));//调转当年计入个人账户本金金额
		    	}
		    if(aa.get("aae001f")-0==aae035-1&&aae035-1>=1998){ 
		    	if(aa.get("aae042f")-0>aae042-0){
		    	aic089=aa.get("aae382f");		
		    	aae042=aa.get("aae042f")
					}
		    	}
		    if(aa.get("aae001f")==1997){ aic093=aa.get("aae382f");}
		    if(aa.get("aae001f")<aae001min) aae001min=aa.get("aae001f");
			if(count==0){ aae030=aa.get("aae041f");}		
			if(aae030>aa.get("aae041f")&&aa.get("aae041f")>0) aae030=aa.get("aae041f");
			aae201=aae201+parseFloat(aa.get("aae202f"));
			if(aae473=='1')
			aic084=aic084+aa.get("aae180f")*aa.get("aae202f")*0.12;
			if(aae473=='2'){
				if(aa.get("aaa042f")>0.12) {
				aic084=aic084+aa.get("aae180f")*aa.get("aae202f")*aa.get("aaa042f");
				}
				else {

				aic084=aic084+aa.get("aae180f")*aa.get("aae202f")*0.12;}
				}
			count=count+1;
			if(aa.get("aaa042f")==0.0000) aa.set("aaa042f","");
			if(aa.get("aaa041f")<=0.0000) aa.set("aaa041f","");
			if(aa.get("aae381")<=0) aa.set()
			if(aa.get("aae202f")=='0' && aa.get("aae381")>0){
				var cc=parseFloat(aa.get("aae382"))-parseFloat(bb.get("aae382"));
				if(cc>0)
				itemData[i].data.aae381f = cc.toFixed(2);
				else 
				itemData[i].data.aae381f = "";
				}
				j++;
			}	
			if(aa.get("aae001")==year) document.all.aic079.value=parseFloat(aa.get("aae202f")); 			
		}
		aic083=parseFloat(aic089)+parseFloat(aic082);		
		document.all.aae030.value=aae030;
		document.all.aae031.value=aae031;
		document.all.aae201.value=aae201;
		document.all.aic093.value=aic093;
		document.all.aic089.value=(aic089-aic093).toFixed(2);
		document.all.aic082.value=aic082;
		document.all.aic083.value=aic083.toFixed(2);
		document.all.aic084.value=aic084.toFixed(2);
		document.all.aac007.value=aae030;
//		document.all.aab305.value=aae030;
		document.all.aac049.value=aae030;
		document.all.aac032.value=aae030;
		document.all.aic102.value=(aic083+parseFloat(document.all.aic084.value)).toFixed(2);
		finalValue();
}
function countAAE382(){
	var gridItemStore=Ext.getCmp("list1").store;
	for(var i=0;i<gridItemStore.data.length;i++){
		var aa=gridItemStore.data.itemAt(i);
		if(aa.get("isselect")==true){
		var aae382=0;
		var aae273=0;		
			aae382=parseFloat(aa.get("aae381f"))+parseFloat(aa.get("aae269f"));
			aae273=parseFloat(aa.get("aae264f"))+parseFloat(aa.get("aae265f"));
				for(var j=i-1;j>=0;j--){
					if(gridItemStore.data.itemAt(j).get("isselect")==true){
					aae382=aae382+parseFloat(gridItemStore.data.itemAt(j).get("aae382f"));
					aae273=aae273+parseFloat(gridItemStore.data.itemAt(j).get("aae273f"));
					 break;
					}
				}			
				odin.ext.getCmp('list1').store.data.itemAt(i).set('aae382f',aae382.toFixed(2));
				odin.ext.getCmp('list1').store.data.itemAt(i).set('aae273f',aae273.toFixed(2));
			}		
	}
}
function finalValue(){
   var count=0;
   var baowen="";
	var gridItemStore=Ext.getCmp("list1").store;
	var itemData = new Array();
	var aae=document.all.aae031.value
	for(var i=0;i<gridItemStore.data.length;i++){
		var aa=gridItemStore.data.itemAt(i);
		var aae042=aa.get("aae042");		
		if(aa.get("isselect")==true){
		baowen=baowen+aa.get("aaz341f")+"|"+aa.get("aac001f")+"|"+aa.get("aab301f")+"|"+"330499|"
		+aa.get("aab300f")+"|"+aa.get("aae001f")+"|"+aa.get("aae041f")+"|"+aa.get("aae042f")
		+"|"+aa.get("aae202f")+"|"+aa.get("aae180f")+"|";
		if(aa.get("aaa042f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aaa042f")+"|";	
		if(aa.get("aaa043f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aaa043f")+"|";	
		if(aa.get("aaa041f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aaa041f")+"|";	
		if(aa.get("aae381f")==0&&aa.get("aae382f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aae381f")+"|";	
		if(aa.get("aae264f")==0&&aa.get("aae382f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aae264f")+"|";	
		if(aa.get("aae269f")==0&&aa.get("aae382f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aae269f")+"|";	
		if(aa.get("aae265f")==0&&aa.get("aae382f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aae265f")+"|";	
		if(aa.get("aae382f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aae382f")+"|";	
		if(aa.get("aae273f")==0&&aa.get("aae382f")==0){
		baowen=baowen+"|";
		} else baowen=baowen+aa.get("aae273f")+"|";	
		baowen=baowen+ aa.get("aae013f")+"\n";
		count=count+1;
		}
	}
	document.all.baowen.value=baowen;
	document.all.num.value=count;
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
function changeaac006(){
	var a=document.all.aac006f.value;
	document.all.aac006.value=a.replace(/-/g,"");
}
function changeaae035(){
	var a=document.all.aae035f.value;
	document.all.aae035.value=a.replace(/-/g,"");
}
function changeaae036(){
	var a=document.all.aae036f.value;
	document.all.aae036.value=a.replace(/-/g,"");
}
function save(){
	setValue();
	odin.submit(InformationTableUpFrom,saveSucc,saveFail);
}
 var aaz002;
function saveSucc(response){
//	alert("保存成功");
	aaz002=response.data;
	odin.confirm("保存成功,是否打印单据",doOther,"提示");
}
function doOther(btn)
    {
    	var eac071=document.all.eac071.value;
    	var aac001=document.all.aac001.value;
    	var eac165=document.all.aae473.value;
    	if(eac165=='2'){ eac165='1';}
    	else { eac165='0';}
    	if(btn=="ok"){
    		odin.billPrint("JX01010129","","aaz002 "+aaz002,true);
    		if(eac071=='2'){
    			odin.billPrint("JX04210001","","aaz002 "+aaz002,true);
//    			odin.billPrint("JX04210002","","aaz002 "+aaz002,true);
    			odin.billPrint("JX04210015","","aaz002 "+aaz002+" aac001 "+aac001+" eac165 "+eac165,true);
    		}
    		else{
//    			if(eac165=='0'){
//    				odin.billPrint("JX04210005","","aaz002 "+aaz002+" aac001 "+aac001,true);
//    			}
//    			else{
//    				odin.billPrint("JX04210012","","aaz002 "+aaz002+" aac001 "+aac001,true);
//    			}
    			
    			odin.billPrint("JX04210008","","aaz002 "+aaz002+" aac001 "+aac001,true);
    			odin.billPrint("JX04210015","","aaz002 "+aaz002+" aac001 "+aac001+" eac165 "+eac165,true);
    		}
    		//odin.billPrint("JX04210002","","aaz002 "+aaz002,true);
    		
    	}
        odin.reset();
    }
function saveFail(response){
alert(response.data);
}
function clear(){
odin.reset();
}
function query(){
} 
function compute(){
}

