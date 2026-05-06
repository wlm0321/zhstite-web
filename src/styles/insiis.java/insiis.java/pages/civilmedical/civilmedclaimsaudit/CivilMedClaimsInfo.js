var expsum=0;
var cmflag=1;
var cs=0;
var bxqx=15000;
//获取用户区域权限  
var ua_aab301="";
var num_aab301=0;
var ua_eab009="";
var num_eab009=0;
var ua_eab030="";
var num_eab030=0;
var AreaList="";
var expbxbl=0.5;
function getUserArea(){
//	alert(userid);
	getUserAreaList(userid,getUASucc,null);
}
function getUASucc(response){
	for(var i=0;i<response.data.length;i++){
//		list_01=list_01+"<option value='"+response.data[i].aaa102+"'>"+response.data[i].aaa103+"</option>";
		if(response.data[i].aaa100=="AAB301"){
			ua_aab301=response.data[i].aaa102;
			num_aab301=num_aab301+1;
		}else if(response.data[i].aaa100=="EAB009"){
			ua_eab009=response.data[i].aaa102;
			num_eab009=num_eab009+1;
		}else if(response.data[i].aaa100=="EAB030"){
			ua_eab030=response.data[i].aaa102;
			num_eab030=num_eab030+1;
		}else{
			
		}
		AreaList=AreaList+i+"-"+response.data[i].aaa100+"-"+response.data[i].aaa102+"\n";
	}
//	alert(AreaList);
	setAreaAAB301();
}
function setAreaAAB301(){
	if(ua_aab301!=""&&num_aab301==1){
//		alert(ua_aab301.toString()+"-"+num_aab301.toString());
		odin.loadDataForSelectStore('aab301','AAB301',null," aaa100='AAB301' and aaa102="+ua_aab301,true);
		odin.setSelectValue("aab301",ua_aab301);
		getEab009();
		setAreaEAB009();
	}
}
function setAreaEAB009(){
	if(ua_eab009!=""&&num_eab009==1){
//		alert(ua_eab009.toString()+"-"+num_eab009.toString());
		odin.loadDataForSelectStore('eab009','EAB009',null," aaa100='EAB009' and aaa102="+ua_eab009,true);
		odin.setSelectValue("eab009",ua_eab009);
		getEab030();
		setAreaEAB030();
	}else{
		getEab009();
	}
}
function setAreaEAB030(){
	if(ua_eab030!=""&&num_eab030==1){
//		alert(ua_eab030.toString()+"-"+num_eab030.toString());
		odin.loadDataForSelectStore('eab030','EAB030',null," aaa100='EAB030' and aaa102="+ua_eab030,true);
		odin.setSelectValue("eab030",ua_eab030);
	}else{
		getEab030();
	}
}
/////查询条件动态添加/////////////////////////////////////////////
var list_01="<option value='0'>=请选择=</option>";//查询条件 
var list_02="";//操作符 
var list_03="";//查询值 
var list_04="";//逻辑符 
var rowID =0;//行数
var oper_ID="";//操作的行
var addSql="";//新增的查询SQL

function findObj(theObj, theDoc){ 
   var p, i, foundObj;
    if(!theDoc) theDoc = document; 
   if( (p = theObj.indexOf("?")) > 0 && parent.frames.length) {
       theDoc = parent.frames[theObj.substring(p+1)].document;   
       theObj = theObj.substring(0,p); 
   } 
   if(!(foundObj = theDoc[theObj]) && theDoc.all) foundObj = theDoc.all[theObj]; 
   for(i=0; !foundObj && i < theDoc.forms.length; i++) foundObj = theDoc.forms[i][theObj]; 
   for(i=0; !foundObj && theDoc.layers && i < theDoc.layers.length; i++) foundObj = findObj(theObj,theDoc.layers[i].document); 
   if(!foundObj && document.getElementById) foundObj = document.getElementById(theObj); return foundObj;
}

//添加一个参与人填写行
function AddSignRow(){ //读取最后一行的行号，存放在txtTRLastIndex文本框中
   var txtTRLastIndex = findObj("txtTRLastIndex",document);
   rowID = parseInt(txtTRLastIndex.value);
//   alert("添加第"+rowID+"行");
   
   var signFrame = findObj("SignFrame",document);
   //添加行
   var newTR = signFrame.insertRow(signFrame.rows.length);
   newTR.id = "SignItem" + rowID;
   
   //添加列:序号
   var newNameTD=newTR.insertCell(0);
   //添加列内容
   newNameTD.innerHTML = "<label style='width=32px;text-align:center;'>"+newTR.rowIndex.toString()+"</label>";
   
   //添加列: 查询条件
   var newNameTD=newTR.insertCell(1);
   //添加列内容
   var add01="<select name='queryConditions" + rowID + "' id='queryConditions"+ rowID +"' onchange='setVal("+rowID.toString()+")' style='width=110px;text-align:center;'>\n"+list_01+"\n</select>";
   newNameTD.innerHTML = add01;
   
   //添加列:操作符
   var newEmailTD=newTR.insertCell(2);
   //添加列内容
   var add02="<select name='operator" + rowID + "' id='operator"+ rowID +"' style='width=110px;text-align:center;'>\n"+list_02+"\n</select>";
   newEmailTD.innerHTML = add02;
   
   //添加列:查询值
   var newEmailTD=newTR.insertCell(3);
   //添加列内容
   var add03="<select name='queryValue" + rowID + "' id='queryValue"+ rowID +"' style='width=110px;text-align:center;'>\n"+list_03+"\n</select>";
   newEmailTD.innerHTML = add03;
   
   //添加列:逻辑符
   var newEmailTD=newTR.insertCell(4);
   //添加列内容
   var add04="<select name='logicSymbol" + rowID + "' id='logicSymbol"+ rowID +"' style='width=64px;text-align:center;'>\n"+list_04+"\n</select>";
   newEmailTD.innerHTML = add04;
   
   //添加列:删除按钮
   var newDeleteTD=newTR.insertCell(5);
   //添加列内容
   newDeleteTD.innerHTML = "<div align='center' style='width:40px'><a href='javascript:;' onclick=\"DeleteSignRow('SignItem" + rowID + "')\">删除</a></div>";
   
   //将行号推进下一行
   txtTRLastIndex.value = (rowID + 1).toString() ;
}
//删除指定行
function DeleteSignRow(rowid){
   var signFrame = findObj("SignFrame",document);
   var signItem = findObj(rowid,document);
   
   //获取将要删除的行的Index
   var rowIndex = signItem.rowIndex;
   
   //删除指定Index的行
   signFrame.deleteRow(rowIndex);
   
   // 重新排列序号，如果没有序号，这一步省略
   for(i=rowIndex;i<signFrame.rows.length;i++){
      signFrame.rows[i].cells[0].innerHTML = i.toString();
   }
}//清空列表
function ClearAllSign(){
   if(confirm('确定要清空所有查询条件吗？')){
          var signFrame = findObj("SignFrame",document);
          var rowscount = signFrame.rows.length;
       
          //循环删除行,从最后一行往前删除
          for(i=rowscount - 1;i > 0; i--){
           signFrame.deleteRow(i);
          }
       
          //重置最后行号为1
          var txtTRLastIndex = findObj("txtTRLastIndex",document);
          txtTRLastIndex.value = "1";
       
          //预添加一行
          AddSignRow();
   }
}
function getSelectElements(aaa100,aaa105,valFlag){
	if(valFlag=="1"){
		getElements(aaa100,aaa105,getSucc,getFail);
	}else if(valFlag=="2"){//添加操作符
		getElements(aaa100,aaa105,getSucc2,null);
	}else if(valFlag=="3"){//添加查询值
		getElements(aaa100,aaa105,getSucc3,null);
	}else if(valFlag=="4"){//添加逻辑符
		getElements(aaa100,aaa105,getSucc4,null);
	}else{
		
	}
}
function getSucc(response){
	for(var i=0;i<response.data.length;i++){
		list_01=list_01+"<option value='"+response.data[i].aaa102+"'>"+response.data[i].aaa103+"</option>";
	}
}
function getFail(response){
	
}
function getSucc2(response){
	document.getElementById("operator"+oper_ID).options.length=0;
	for(var i=0;i<response.data.length;i++){
		document.getElementById("operator"+oper_ID).options.add(new Option(response.data[i].aaa103,response.data[i].aaa102));
	}
	document.getElementById("operator"+oper_ID).options[3].selected="selected";
}
function getSucc3(response){
	document.getElementById("queryValue"+oper_ID).options.length=0;
	for(var i=0;i<response.data.length;i++){
		document.getElementById("queryValue"+oper_ID).options.add(new Option(response.data[i].aaa103,response.data[i].aaa102));
	}
}
function getSucc4(response){
	document.getElementById("logicSymbol"+oper_ID).options.length=0;
	for(var i=0;i<response.data.length;i++){
		document.getElementById("logicSymbol"+oper_ID).options.add(new Option(response.data[i].aaa103,response.data[i].aaa102));
	}
}
function produceVal(code){
	document.getElementById("queryValue"+oper_ID).options.length=0;
	if(code=="AAE002"){//新增年月
		produceDate(18);
	}else if(code=="EAC061"){//注销年月
		produceDate(18);
	}else if(code=="AAE217_A"){
		produceDate(18);
	}else if(code=="AAE217_B"){
		produceDate(18);
	}else{
		
	}
}
function produceDate(monthNum){
	var today = new Date(); 
	var todayyear = today.getYear();
	var todaymonth = today.getMonth() + 1;
	var todayday = today.getDate();//只生成到月,暂时不用
	var yyyyMM = "";
	for(var i=0;i<monthNum;i++){
		yyyyMM=todayyear.toString()+FnFormatLessTen(todaymonth);
		document.getElementById("queryValue"+oper_ID).options.add(new Option(yyyyMM,yyyyMM));
		todaymonth=todaymonth-1;
		if(todaymonth==0){
			todayyear=todayyear-1;
			if(todayyear<1999){
				break;
			}
			todaymonth=12;
		}
	}
}
function FnFormatLessTen(in_number)
{
   if (in_number<10)
   {
       return("0"+in_number)
   }else{
       return(in_number)
   }
}
function setVal(operatorID){
	oper_ID=operatorID;
	var selectVal=document.getElementById("queryConditions"+oper_ID).options[document.getElementById("queryConditions"+oper_ID).selectedIndex].value;
	var selectTxt=document.getElementById("queryConditions"+oper_ID).options[document.getElementById("queryConditions"+oper_ID).selectedIndex].text;
//	odin.alert(selectVal);
	var selVal=selectVal.split(".");
//	alert("添加数据ID号:"+operatorID);
	if(selectVal==0){//选择第一项<=请选择=>项,清空列表
		document.getElementById("operator"+oper_ID).options.length=0;
		document.getElementById("queryValue"+oper_ID).options.length=0;
		document.getElementById("logicSymbol"+oper_ID).options.length=0;
	}else if(selVal[1]=="AAE002"){//选择的项需动态生成的<新增年月>
		getSelectElements("OPERATOR","","2");
		produceVal(selVal[1]);
		getSelectElements("LOGIC","","4");
	}else if(selVal[1]=="EAC061"){//选择的项需动态生成的<注销年月>
		getSelectElements("OPERATOR","","2");
		produceVal(selVal[1]);
		getSelectElements("LOGIC","","4");
	}else if(selVal[1]=="AAE217_A"){//选择的项需动态生成的<注销年月>
		getSelectElements("OPERATOR","","2");
		produceVal(selVal[1]);
		getSelectElements("LOGIC","","4");
	}else if(selVal[1]=="AAE217_B"){//选择的项需动态生成的<注销年月>
		getSelectElements("OPERATOR","","2");
		produceVal(selVal[1]);
		getSelectElements("LOGIC","","4");
	}else{//选择的项代码表中有值的,通过代码表获取
		getSelectElements("OPERATOR","","2");
		getSelectElements(selVal[1],"","3");
		getSelectElements("LOGIC","","4");
	}
}
function AssemblySQL(){
	var sVal1="";//查询条件
	var sVal2="";//操作符
	var sVal3="";//查询值
	var sVal4="";//逻辑符
	var sPare="";//括号
	var sLike="";//选中包含逻辑符
	addSql=" and";
//	alert("rowID:"+rowID);
	for(i=1;i<=rowID;i++){
//		alert("i:"+i);
		if(document.all("queryConditions"+i)!=null){
			sVal1=document.getElementById("queryConditions"+i).options[document.getElementById("queryConditions"+i).selectedIndex].value;
//			alert("sVal1:"+sVal1);
			if(sVal1!=0){
				var sSql="";
				
				sVal2=document.getElementById("operator"+i).options[document.getElementById("operator"+i).selectedIndex].value;
				sVal3=document.getElementById("queryValue"+i).options[document.getElementById("queryValue"+i).selectedIndex].value;
				sVal4=document.getElementById("logicSymbol"+i).options[document.getElementById("logicSymbol"+i).selectedIndex].value;
				//添加百分号
				if(sVal2=="like"){
					sLike="%";
				}else{
					sLike="";
				}
				//拼装SQL
				if(sVal1=="HKC9.EAC061"){
					//将注销日期的'2000-01-01'格式设置为'200001'格式,查询出人员ID
					sSql="hkc1.hkc001 in (select hkc001 from hkc9 where hkc9.hkc303 in ('4','5','6','7') and hkc9.hkc050='6' and substr("+sVal1+",1,4)||substr("+sVal1+",6,2) "+sVal2+" '"+sLike+sVal3+sLike+"')";
				}else if(sVal1=="HKC1.AAE002"){
					sSql="hkc1.hkc001 in (select hkc001 from hkc1 where hkc1.aae100='1' and "+sVal1+" "+sVal2+" '"+sLike+sVal3+sLike+"')";
				}else if(sVal1=="HK25.AAE217_A"){
					sSql="hkc1.hkc001 in (select hkc001 from hk25 where HK25.FUNCTIONID IN ('565f67c71d41f03740356eff9f33c4c8','2b45a9ed0ab06325389b450e7d13a6eb') AND "+
						 "substr(to_char("+sVal1.substr(0,11)+",'yyyy-mm-dd'),1,4)||substr(to_char("+sVal1.substr(0,11)+",'yyyy-mm-dd'),6,2) "+sVal2+" '"+sLike+sVal3+sLike+"')";
				}else if(sVal1=="HK25.AAE217_B"){
					sSql="hkc1.hkc001 in (select hkc001 from hk25 where HK25.FUNCTIONID IN ('6c0f819856888990269f47ca89c31557','54fa12c41d813b1a1be61aa5ea614c98') AND (HK25.HKC184='1' OR HK25.HKC184 IS NULL) AND "+
						 "substr(to_char("+sVal1.substr(0,11)+",'yyyy-mm-dd'),1,4)||substr(to_char("+sVal1.substr(0,11)+",'yyyy-mm-dd'),6,2) "+sVal2+" '"+sLike+sVal3+sLike+"')";
				}else{
					sSql=sVal1+" "+sVal2+" '"+sLike+sVal3+sLike+"'";
				}
				
				//添加括号
				if(sVal4=="or"&&(sPare==""||sPare==")")){
					sPare="(";
					addSql=addSql+" "+sPare+sSql+" "+sVal4;
				}else if(sVal4=="and"&&sPare=="("){
					sPare=")";
					addSql=addSql+" "+sSql+sPare+" "+sVal4;
				}else{
					addSql=addSql+" "+sSql+" "+sVal4;
				}
			}
		}
	}
	if(sPare=="("){
		addSql=addSql.substr(0,addSql.length-3)+")";
	}else{
		addSql=addSql.substr(0,addSql.length-3);
	}
//	alert(addSql);
}

	/////////////////////////////////////////////////////////////////////////////////////
var arrayStore = new Array(); 
var fileNameSim = "低保人员信息导出";
var sheetNameSim ="低保人员信息导出";
var querySQLSim = "";


var fileNameSim2 = "人员发放信息导出";
var sheetNameSim2 ="人员发放信息导出";
var querySQLSim2 = "";

/**
 * 查询
 */
function query(){
//	var eae031=document.all.eae031.value;
//	alert(document.all.aac001.value);
	var filter=document.all.filter.value;
	var aac001=document.all.aac001.value;
	var eae031=document.all.eae031.value;
//	alert(aac001);
	if(aac001==''||aac001==0||aac001==null){
		alert("请输入人员信息!");
		return;
	}
	AssemblySQL();
	if(eae031!=null&&eae031!=""){
		filter=filter+" and "+eae031;
	}
	if(aac001!=null&&aac001!=""&&aac001!=0){
		filter=filter+" and (hkc1.aac001="+aac001+" or hkc1.aac001 in (select aac001 from hkc1 where hkc001 in (select hkc001 from hkc2 a where ( a.hkc305 is null or a.hkc305!='0') and a.aac001 ="+aac001+") and aae100='1'))";
	}
	queryList(filter);	
	var hkc001=document.all.hkc001.value;
	var ake010S=document.all.ake010S.value.replace(/-/g,"");
	var ake010E=document.all.ake010E.value.replace(/-/g,"");
	var bxzqflag=document.all.bxzqflag.value.replace(/-/g,"");
	var bxzq=document.all.bxzq.value;
	var aac003=document.all.aac003.value;
	var aae135=document.all.aae135.value;
	var flag=document.all.flag.value;
	var dto={};
	dto.aac001=aac001;
	dto.hkc001=hkc001;
	dto.ake010S=ake010S;
	dto.ake010E=ake010E;
	dto.bxzqflag=bxzqflag;
	dto.bxzq=bxzq;
	dto.aac003=aac003;
	dto.aae135=aae135;
	dto.flag=flag;
//	alert(odin.encode(dto));
	takeMedExpenses(dto,takeMedExpSucc,takeMedExpFail);
	selectquery();
}

//简易查询条件
function filterChange(){
	var aab301=document.all.aab301.value;
	var eab009=document.all.eab009.value;
	var eab030=document.all.eab030.value;
	var hkc013=document.all.hkc013.value;//家庭户口
	var hkc010=document.all.hkc010.value;//家庭类别
	var hkc012=document.all.hkc012.value;//低保类型
	var hkc028=document.all.hkc028.value;//健康状况 
	var jzlb=document.all.jzlb.value;//救助类别
	var hkc009=document.all.hkc009.value;//申请类别
	var hkc187=document.all.hkc187.value;//是否集中供养
	var hkc015=document.all.hkc015.value;//困难类型
	var filter="";
	if(aab301!=null&&aab301!=""){
		filter=" and hkc1.aab301='"+aab301+"'";
	}
	if(eab009!=null&&eab009!=""){
		filter=filter+" and hkc1.eab009='"+eab009+"'";
	}
	if(eab030!=null&&eab030!=""){
		filter=filter+" and hkc1.eab030='"+eab030+"'";
	}
	if(hkc013!=null&&hkc013!=""){
		filter=filter+" and hkc1.hkc013='"+hkc013+"'";
	}
	if(hkc010!=null&&hkc010!=""){
		filter=filter+" and hkc1.hkc010='"+hkc010+"'";
	}
	if(hkc012!=null&&hkc012!=""){
		filter=filter+" and hkc1.hkc012='"+hkc012+"'";
	}
	if(hkc028!=null&&hkc028!=""){
		filter=filter+" and exists(select 1 from hkc2 where hkc2.hkc001=hkc1.hkc001 and (hkc2.hkc305 is null or hkc2.hkc305!='0') and hkc028='"+hkc028+"') ";
	}
	if(jzlb!=null&&jzlb!=""){
		if(jzlb=="0"){//为低保
			filter=filter+" and hkc1.hkc009 in('1','2') ";
		}else{
			filter=filter+" and hkc1.hkc009 in('3','4') ";
		}
	}
	if(hkc009!=null&&hkc009!=""){
		filter=filter+" and hkc1.hkc009='"+hkc009+"'";
	}
	if(hkc015!=null&&hkc015!=""){
		filter=filter+" and hkc1.hkc015='"+hkc015+"'";
	}
	if(hkc187!=null&&hkc187!=""){
		if(hkc187=="0"){
			filter=filter+" and (hkc1.hkc187 is null or hkc1.hkc187='0')";
		}else{
			filter=filter+" and hkc1.hkc187='"+hkc187+"'";
		}
	}
	document.all.filter.value=filter;
}

var tab=null;
function beforeTabChange(tabPanel,newTab,currentTab){
    if(newTab.getId()=="tab2"){//操作日志信息
    	var oldaac001=document.all.oldaac001.value;
    	var aac001=document.all.aac001.value;
        tab="tab2";
        if(aac001!=null&&aac001!=""){
        	doSelect(aac001);
        }
    }   
    if(newTab.getId()=="tab3"){//家庭成员信息
    	var oldaac001=document.all.oldaac001.value;
    	var hkc001=document.all.hkc001.value;
        tab="tab3";
        if(hkc001!=null&&hkc001!=""){
        	iframe.location.href=contextPath+"/pages/civilmgmt/allaroundquery/FamilyInfo.jsp?hkc001="+hkc001;
        }else{
        	iframe.location.href=contextPath+"/pages/civilmgmt/allaroundquery/FamilyInfo.jsp?hkc001=-1";
        }
    }    
    if(newTab.getId()=="tab4"){//家庭成员信息
        tab="tab4";
        query2();
    } 
    
}

function doquery(grid,rowIndex,e){
	//alert(rowIndex);
	var aac001=grid.store.data.itemAt(rowIndex).get("aac001");
	var hkc001=grid.store.data.itemAt(rowIndex).get("hkc001");
	doSelect(aac001);
	document.all.hkc001.value=hkc001;
	//takeFamilyInfo(hkc001);
}

function selectquery(){
	var aac001=document.all.aac001.value;
//	alert(1);
//	alert("aac001:"+record.aac001+"\naac003:"+record.aac003+"\neac001:"+record.eac001+"\naae135:"+record.aae135+"\naaz001:"+record.aaz001);
//	document.all.aac001.value=record.aac001;
//	document.all.aac003.value=record.aac003;
//	document.all.eac001.value=record.eac001;
//	document.all.aae135.value=record.aae135;
//	document.all.aaz001.value=record.aaz001;
	//通过家庭成员查询时,不显示个人信息
	//queryList(" and hkc1.aac001="+aac001);
	//通过家庭成员查询时,只显示个人信息
	//queryList(" and (hkc1.aac001="+aac001+" or hkc2.aac001="+aac001+")");
	//通过家庭成员查询时,显示该户所有人员信息.
	queryList(" and (hkc1.aac001="+aac001+" or hkc1.aac001 in (select aac001 from hkc1 where hkc001 in (select hkc001 from hkc2 a where ( a.hkc305 is null or a.hkc305!='0') and a.aac001 ="+aac001+") and aae100='1'))");
	doSelect(aac001);
}

function doSelect(aac001){
	document.all.aac001.value=aac001;
	takeHK25(aac001,takeHk25Succ,takeHkFail);
//	var hkc001=document.all.hkc001.value;
//	var ake010S=document.all.ake010S.value.replace(/-/g,"");
//	var ake010E=document.all.ake010E.value.replace(/-/g,"");
//	var bxzqflag=document.all.bxzqflag.value.replace(/-/g,"");
//	var dto={};
//	dto.aac001=aac001;
//	dto.hkc001=hkc001;
//	dto.ake010S=ake010S;
//	dto.ake010E=ake010E;
//	dto.bxzqflag=bxzqflag;
//	takeMedExpenses(dto,takeMedExpSucc,takeMedExpFail)
}

//获取低保核对申请未审核信息
function takeHk25Succ(response){
	var list=response.data;
	var grid=Ext.getCmp('grid2').store;
	var data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		data[i]=new Ext.data.Record({});
		var d=response.data[i].aae217;
		var d1= new Date(d.time);
		data[i].data.aac001=response.data[i].aac001;
		data[i].data.hkc001=response.data[i].hkc001;
		data[i].data.opseno=response.data[i].opseno;
		data[i].data.functionid=response.data[i].functionid;
		data[i].data.title=response.data[i].title;
		data[i].data.aae011=response.data[i].aae011;
		//alert(d1.toString());
		data[i].data.aae217=d1.getYear()+"-"+(d1.getMonth()+1)+"-"+d1.getDate()+" "+d1.getHours()+":"+d1.getMinutes()+":"+d1.getSeconds();
		data[i].data.aae012=response.data[i].aae012;
		data[i].data.aac003=response.data[i].aac003;
		data[i].data.aae135=response.data[i].aae135;
	}
	grid.removeAll();
	grid.add(data);
}

function takeHkFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	return;
}

/**
 * 打开条件设定，设定好条件直接查询
 */
function openSetFilter(){
	var filter=document.all.filter.value;
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/allaroundquery/SetFilter.jsp?eae003=80",arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
	
		//alert(rs);
	if(rs!=null){
		
		if(rs.eae031!=null&&rs.eae031!=""){
			filter=filter+" and "+rs.eae031;
		}
		document.all.eae031.value=rs.eae031;
		queryList(filter);
		arrayStore = rs.listData;
		
		var oweStore=Ext.getCmp("list1").store;
  		var listData=new Array(arrayStore.length);	
  		for(i=0;i<arrayStore.length;i++){
            listData[i] = new Ext.data.Record({});
            listData[i].data.lbrackrt=arrayStore[i].data.lbrackrt;
	  		listData[i].data.field=arrayStore[i].data.field;
	  		listData[i].data.operator=arrayStore[i].data.operator;
	  		listData[i].data.value=arrayStore[i].data.value;
	  		listData[i].data.values=arrayStore[i].data.values;
	  		listData[i].data.rbracket=arrayStore[i].data.rbracket;
	  		listData[i].data.logic=arrayStore[i].data.logic;	
	  		listData[i].data.aaa100=arrayStore[i].data.aaa100;	
        }
		oweStore.removeAll();
  		oweStore.add(listData);	
	}
}

function queryList(filter){
	var sql="select distinct decode(hkc1.aae100,'0','注销','1','正常','其他') aae100,hkc1.aac001,hkc1.hkc001,"+
			"ac01.aac003,ac01.aae135,hkc1.hkc188,hkc1.aab301,hkc1.eab009,hkc1.eab030,hkc1.aae006,hkc1.hkc009,"+
			"hkc1.hkc013,hkc1.hkc010,hkc1.hkc014,hkc1.hkc176,to_char(hkc1.hkc178,'yyyy-mm-dd') hkc178,"+
			"decode(hkc1.aae100,'0',hkc9.eac061,null) eac061,hkc1.hkc077,hkc3.hkc093,hkc1.hkc021,hkc1.aae008,"+
			"hkc1.aae010,hkc1.hkc200,hkc1.hkc301,hkc1.hkc321,hkc1.hkc322 " +
			"from Hkc1 ,Ac01 ,Hkc9 ,Hkc3 " +
			"where hkc1.aac001=ac01.aac001 and hkc1.hkc001=hkc3.hkc001 and hkc1.hkc001=hkc9.hkc001(+) ";
		
	sql=sql+filter+addSql+" order by ac01.aae135";
	document.all.txtSql1.value=sql;
//	odin.alert(sql);
	querySQLSim="select distinct decode(hkc1.aae100,'0','注销','1','正常','其他') 状态,ac01.aac003  姓名,"+
				"ac01.aae135 身份证,hkc1.hkc188 低保证号,Sbp_Public.f_Get_Codeview('AAB301',hkc1.aab301) 区,"+
				"Sbp_Public.f_Get_Codeview('EAB009',hkc1.eab009) 镇街道,Sbp_Public.f_Get_Codeview('EAB030',hkc1.eab030) 村社区,"+
				"hkc1.aae006 住址,Sbp_Public.f_Get_Codeview('HKC009',hkc1.hkc009) 申请类别," +
			    "Sbp_Public.f_Get_Codeview('HKC013',hkc1.hkc013) 家庭户口,Sbp_Public.f_Get_Codeview('HKC010',hkc1.hkc010) 家庭类别," +
				"hkc1.hkc014 家庭总人口,hkc1.hkc176 享受待遇人数,to_char(hkc1.hkc178,'yyyy-mm-dd') 初次享受待遇时间,"+
				"decode(hkc1.aae100,'0',hkc9.eac061,null) 注销时间,hkc1.hkc077 救助总金额,hkc3.hkc093 家庭合计收入,hkc1.hkc021 致贫原因," +
				"Sbp_Public.f_Get_Codeview('AAE008',hkc1.aae008) 发放银行,hkc1.aae010 银行账号," +
				"hkc1.hkc200 银行卡开户姓名,hkc1.hkc301 银行卡开户身份证,hkc1.hkc321 用电户号,hkc1.hkc322 用电户名 "+
				"from Hkc1 ,Ac01 ,Hkc9 ,Hkc3 " +
				"where hkc1.aac001=ac01.aac001 and hkc1.hkc001=hkc3.hkc001 and hkc1.hkc001=hkc9.hkc001(+) "+ filter + addSql +" order by ac01.aae135";
	document.all.txtSql2.value=querySQLSim;
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	
	var hzssl="select " +
				" nvl(sum(nvl(a.hkc014,0)),0),nvl(sum(nvl(a.hkc176,0)),0),nvl(sum(nvl(a.hkc077,0)),0) " +
				" from ("+sql+") a" ;
//	hzssl=hzssl+filter+addSql;
	document.all.txtSql3.value=hzssl;
	//计算查询列表的汇总信息		
	calc(hzssl,calcSucc,null);
}


function calcSucc(response){
	if(response!=null){
		document.all.hkc014.value=response.data.hkc014;
		document.all.hkc176.value=response.data.hkc176;
		document.all.hkc077.value=response.data.hkc077;
	}
}

//////////////////获取业务的操作日志////////////////////////////
function getChangeInfo(grid,rowIndex,e){
    var opseno=grid.store.data.itemAt(rowIndex).get("opseno");
    showOriOpLog(opseno);
}

///////////////////界面还原///////////////////////////
function showOriOpLog(opseno){
	var src=contextPath+"/sys/OpLogAction.do?method=getOriOpLog&opseno="+opseno;
	
	var aid="orioplog";
	var atitle="界面还原";
	var tabs=top.main.tabs;
	var tab=tabs.getItem(aid);
	if (tab){tabs.remove(tab);}
	top.main.addTab(atitle,aid,src);
}

/*//////////////////获取业务的操作日志////////////////////////////
function getChangeInfo(grid,rowIndex,e){
   
    var aac001=grid.store.data.itemAt(rowIndex).get("aac001");
    if(aac001==''|| aac001==0){
    	odin.alert('不存在该人员！');
    	return;
    }
    //弹出业务日志信息框
    var tabs=top.main;
    var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/allaroundquery/LogInfoList.jsp?aac001="+aac001,tabs,"help:no;status:no;dialogWidth:38;dialogHeight:20");
}
*/

////////////////////设置超链接///////////////////////////  
function changeToUrl(value, params, record,rowIndex,colIndex,ds){
   var aaz216=record.data.aaz216;
   if(value!=""&&value!=null){
      return "<a href='javascript:openWindow2("+aaz216+");'>"+value+"</a>";
   }   
}

function getEab009(){
	odin.setSelectValue("eab009",null);
	clearEab009();
	odin.setSelectValue("eab030",null);
 	clearEab030();
    var aab301=document.all.aab301.value;
    filterChange();
   	odin.loadDataForSelectStore('eab009','EAB009',aab301," aaa102 not in('102','104','106','107','203') ",true);
}

function getEab030(){
	odin.setSelectValue("eab030","");
	clearEab030();
	//alert(eab009);
	var eab009=document.all.eab009.value;
	
	filterChange();
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

/////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
function expPersonInfo(){
	var grid=Ext.getCmp("grid").store;
	if(grid==null||grid.length<=0){
		alert("没有可导出的数据！");
		return false;
	}		
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}	 

function expMedExpenses(){
	var grid=Ext.getCmp("gridexp").store;
	if(grid==null||grid.length<=0){
		alert("没有可导出的数据！");
		return false;
	}		
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}

function query2(){
	var aac001=document.all.aac001.value;
	var bg=document.all.bgAae002.value;
	var ed=document.all.edAae002.value;
	if(aac001!=null&&aac001!=""){
		var sql="select eaz047,aae002,eac046,aae145,aae008,aae010 from ac82 where eae003 in('80','81') and aac001="+aac001;
		querySQLSim2="select aae002 年月,eac046 发放总额,SBP_Public.f_get_codeview('AAE145',aae145)  支付方式," +
				"SBP_Public.f_get_codeview('AAE008',aae008) 发放银行,aae010 发放账号 from ac82 where eae003 in('80','81') and aac001="+aac001;
		if(bg!=null&&bg!=""&&bg!=0){
			sql=sql+" and aae002>="+bg;
			querySQLSim2=querySQLSim2+" and aae002>="+bg;
		}
		if(ed!=null&&ed!=""&&ed!=0){
			sql=sql+" and aae002<="+ed;
			querySQLSim2=querySQLSim2+" and aae002<="+ed;
		}
		odin.loadPageGridWithQueryParams("historyMonthPayInfo",{querySQL:sql,sqlType:"SQL"});
	}
}

function expPersonInfo2(){
	var grid=Ext.getCmp("historyMonthPayInfo").store;
	if(grid==null||grid.length<=0){
		alert("没有可导出的数据！");
		return false;
	}		
	odin.showWindowWithSrc('simpleExpWin2',contextPath+"/pages/civilmgmt/allaroundquery/simpleExpExcelWindow.jsp");	
}	 

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	var eaz047=ds.itemAt(rowIndex).get("eaz047");
	var aac001=document.all.aac001.value;
	
	window.showModalDialog("HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:33;dialogHeight:23");     

}

//获取低保人员的家庭成员信息
function takeFamilyInfo(hkc001){
	if(hkc001!=null&&hkc001!=""){
		checkFamilyInfo(hkc001,takeFamilyInfoSucc,null);
	}
}

function takeFamilyInfoSucc(response){
	//界面赋值基本信息
	document.all.aac001.value=response.data.aac001;
	document.all.aac004.value=response.data.aac004;
	document.all.aac003.value=response.data.aac003;
	document.all.aac006.value=response.data.aac006;
	document.all.aae135.value=response.data.aae135;
	document.all.hkc070.value=response.data.aac003;
	document.all.hkc071.value=response.data.aae135;
	document.all.hkc098.value=response.data.hkc098;
	
	document.all.aae006.value=response.data.aae006;
	
	odin.setSelectValue("aab301",response.data.aab301);
	//getEab009();
	odin.setSelectValue("eab009",response.data.eab009);
	//getEab030();
	odin.setSelectValue("eab030",response.data.eab030);
	
	//赋值支付信息
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.hkc200.value=response.data.hkc200;
	document.all.hkc301.value=response.data.hkc301;
	
	//赋值申请人基本信息
	document.all.hkc001.value=response.data.hkc001;
	odin.setSelectValue("hkc009",response.data.hkc009);
	odin.setSelectValue("hkc010",response.data.hkc010);
	odin.setSelectValue("hkc012",response.data.hkc012);
	odin.setSelectValue("hkc013",response.data.hkc013);
	document.all.hkc014.value=response.data.hkc014;	   		
	odin.setSelectValue("hkc015",response.data.hkc015);
	odin.setSelectValue("hkc016",response.data.hkc016);
	odin.setSelectValue("hkc017",response.data.hkc017);
	document.all.hkc018.value=response.data.hkc018;
	document.all.hkc019.value=response.data.hkc019;
	document.all.hkc070.value=response.data.hkc070;
	document.all.hkc071.value=response.data.hkc071;
	odin.setSelectValue("hkc187",response.data.hkc187);
	
	var hkc020=response.data.hkc020;
	
	document.all.hkc188.value=response.data.hkc188;
	
	//处理帮扶意愿复选框问题
	if(hkc020!=null&&hkc020!=""){
		for(var i=0;i<hkc020.length;i++){
			//alert(hkc020.substr(i,1));
			if(hkc020.substr(i,1)=="1"){
				document.all.hkc020_1.checked=true;
			}
			if(hkc020.substr(i,1)=="2"){
				document.all.hkc020_2.checked=true;
			}
			if(hkc020.substr(i,1)=="3"){
				document.all.hkc020_3.checked=true;
			}
			if(hkc020.substr(i,1)=="4"){
				document.all.hkc020_4.checked=true;
			}
			if(hkc020.substr(i,1)=="5"){
				document.all.hkc020_5.checked=true;
			}
		}
		document.all.hkc020.value=hkc020;
		
	}	   		
    document.all.hkc021.value=response.data.hkc021;       
    document.all.hkc022.value=response.data.hkc022;     
           
	//赋值家庭成员信息
	var grid=Ext.getCmp("gridItem").store;
	var hkc2_list=new Array(response.data.hkc2Data.length);
	//alert(response.data.hkc2Data.length);
	for(var i=0;i<response.data.hkc2Data.length;i++){
		hkc2_list[i]=new Ext.data.Record({});
		hkc2_list[i].data.aac001=response.data.hkc2Data[i].aac001;
  		hkc2_list[i].data.hkc023=response.data.hkc2Data[i].hkc023;
  		hkc2_list[i].data.aae144=response.data.hkc2Data[i].hkc072;
  		hkc2_list[i].data.aac003=response.data.hkc2Data[i].aac003;
  		//alert(response.data.hkc2Data[i]);
  		hkc2_list[i].data.aae135=response.data.hkc2Data[i].aae135;
  		hkc2_list[i].data.age=response.data.hkc2Data[i].age;
  		var aac006=response.data.hkc2Data[i].aac006;
  		if(aac006!=""){
  			hkc2_list[i].data.aac006=aac006.substring(0,4)+"-"+aac006.substring(4,6)+"-"+aac006.substring(6,8);
  		}
  		//alert(response.data.hkc2Data[i].aac006);
  		hkc2_list[i].data.aac004=response.data.hkc2Data[i].aac004;
  		hkc2_list[i].data.hkc073=response.data.hkc2Data[i].hkc073;
  		hkc2_list[i].data.hkc026=response.data.hkc2Data[i].hkc026;
  		hkc2_list[i].data.hkc025=response.data.hkc2Data[i].hkc025;
  		hkc2_list[i].data.hkc027=response.data.hkc2Data[i].hkc027;
  		hkc2_list[i].data.hkc028=response.data.hkc2Data[i].hkc028;
  		hkc2_list[i].data.hkc029=response.data.hkc2Data[i].hkc029;
  		hkc2_list[i].data.aac011=response.data.hkc2Data[i].aac011;
  		hkc2_list[i].data.hkc030=response.data.hkc2Data[i].hkc030;
  		hkc2_list[i].data.hkc031=response.data.hkc2Data[i].hkc031;
  		hkc2_list[i].data.aae044=response.data.hkc2Data[i].aae044;
  		hkc2_list[i].data.hkc032=response.data.hkc2Data[i].hkc032;
  		hkc2_list[i].data.hkc033=response.data.hkc2Data[i].hkc033;
  		hkc2_list[i].data.eac149=response.data.hkc2Data[i].eac149;
  		hkc2_list[i].data.hkc034=response.data.hkc2Data[i].hkc034;
  		hkc2_list[i].data.hkc167=response.data.hkc2Data[i].hkc167;
  		hkc2_list[i].data.hkc168=response.data.hkc2Data[i].hkc168;
  		if(response.data.hkc2Data[i].aac001==document.all.aac001.value){//判断是否为申请人
  			hkc2_list[i].data.hkc999=true;
  		}
  		if(response.data.hkc2Data[i].hkc305!=null&&response.data.hkc2Data[i].hkc305=="0"){
  			hkc2_list[i].data.hkc305=true;
  		}
  		var hkc306=response.data.hkc2Data[i].hkc306;
  		if(hkc306==null||hkc306==""||hkc306==" "){
  			hkc2_list[i].data.hkc306=" ";
  			//alert("1");
  		}else{	
  			hkc2_list[i].data.hkc306=response.data.hkc2Data[i].hkc306;
  		}
	}
	grid.removeAll();
	grid.add(hkc2_list);
	
	//赋值家庭收入信息
	
	document.all.hkc038.value=response.data.hkc038;
	document.all.hkc039.value=response.data.hkc039;
	document.all.hkc040.value=response.data.hkc040;
	document.all.hkc044.value=response.data.hkc044;
	document.all.hkc042.value=response.data.hkc042;
	document.all.hkc046.value=response.data.hkc046;
	document.all.hkc041.value=response.data.hkc041;
	document.all.hkc043.value=response.data.hkc043;
	document.all.hkc045.value=response.data.hkc045;
	document.all.hkc047.value=response.data.hkc047;
	document.all.hkc048.value=response.data.hkc048;
	document.all.hkc049.value=response.data.hkc049;
	document.all.hkc186.value=response.data.hkc186;
	
	//赋值附加信息2
    document.all.hkc144.value=response.data.hkc144;
    document.all.hkc145.value=response.data.hkc145;
    document.all.hkc146.value=response.data.hkc146;
    document.all.hkc154.value=response.data.hkc154;
    document.all.hkc155.value=response.data.hkc155;
    document.all.hkc156.value=response.data.hkc156;
    document.all.hkc157.value=response.data.hkc157;
    document.all.hkc158.value=response.data.hkc158;
    document.all.hkc159.value=response.data.hkc159;
    document.all.hkc161.value=response.data.hkc161;
    document.all.hkc162.value=response.data.hkc162;
    document.all.hkc163.value=response.data.hkc163;
    document.all.hkc164.value=response.data.hkc164;
    document.all.hkc165.value=response.data.hkc165;
    document.all.hkc166.value=response.data.hkc166;
    
    //赋值家庭收入汇总情况
    //赋值村/社区审批意见
    odin.setSelectValue("hkc090",response.data.hkc090); 
    document.all.hkc091.value=response.data.hkc091;
    document.all.hkc092.value=response.data.hkc092;
    document.all.hkc093.value=response.data.hkc093;
    document.all.hkc094.value=response.data.hkc094;
    document.all.hkc095.value=response.data.hkc095;
    document.all.hkc096.value=response.data.hkc096;
    document.all.hkc097.value=response.data.hkc097;
    document.all.hkc098.value=response.data.hkc098;
    document.all.hkc176.value=response.data.hkc176;
    document.all.hkc179.value=response.data.hkc179;
    document.all.hkc180.value=response.data.hkc180;
    document.all.hkc181.value=response.data.hkc181;
    document.all.hkc182.value=response.data.hkc182;
    document.all.hkc183.value=response.data.hkc183;
	
	//alert(response.data.hkc077);
	document.all.hkc077.value=response.data.hkc077;
}
   
function takeMedExpSucc(response){
	//赋值结算费用明细
	var ake010S=response.data.ake010S.toString();
	var ake010E=response.data.ake010E.toString();
	var bxzq_S=response.data.bxzq_S;
	var bxzq_E=response.data.bxzq_E;
	var flag=document.all.flag.value;
	var expsum=0;
	var grid=Ext.getCmp("gridexp").store;
	var exp_list=new Array(response.data.expData.length);
	for(var i=0;i<response.data.expData.length;i++){
		exp_list[i]=new Ext.data.Record({});
		var expcla=response.data.expData[i].expcla;;
		if(expcla=='0'){
			exp_list[i].data.check=true;
		}else if(expcla=='1'||expcla=='2' ||expcla=='3'){
			exp_list[i].data.check=false;
		}else{
			exp_list[i].data.check=true;
		}
		exp_list[i].data.aac001=response.data.expData[i].aac001;
		exp_list[i].data.aaz001=response.data.expData[i].aaz001;
  		exp_list[i].data.aac003=response.data.expData[i].aac003;
  		exp_list[i].data.eac001=response.data.expData[i].eac001;
  		exp_list[i].data.aae135=response.data.expData[i].aae135;
  		exp_list[i].data.aab004=response.data.expData[i].aab004;
  		
  		exp_list[i].data.aae044=response.data.expData[i].aae044
  		var ekb065=response.data.expData[i].ekb065;
  		exp_list[i].data.ekb065=ekb065;
  		var bxbl=response.data.expData[i].bxbl;
  		exp_list[i].data.bxbl=bxbl;
  		exp_list[i].data.aaz308=response.data.expData[i].aaz308;
  		exp_list[i].data.aaz216=response.data.expData[i].aaz216;
  		exp_list[i].data.aae283=response.data.expData[i].aae283;
  		exp_list[i].data.aaz217=response.data.expData[i].aaz217;
  		exp_list[i].data.expcla=expcla;
  		exp_list[i].data.akc194=response.data.expData[i].akc194;
  		if(exp_list[i].data.check){
  			if(flag=='4'||flag=='1'){
  				expsum=accAdd(expsum,ekb065);
  			}else if(flag=='5'){
  				expsum=accAdd(expsum,ekb065*bxbl);
  			}else{
  				expsum=accAdd(expsum,ekb065);
  			}
  		}
	}
	grid.removeAll();
	grid.add(exp_list);
	if(flag=='4'||flag=='1'){
		if(ake010S==bxzq_S && ake010E==bxzq_E){
			expsum=expsum*expbxbl
		}else{
			if(expsum>bxqx){
				expsum=(expsum-bxqx)*expbxbl
			}else{
				expsum=0;
			}
		}
	}
	document.all.expsum.value=expsum.toFixed(2);
	document.all.expcal.value=expsum.toFixed(2);
//	document.all.hkc001.value=response.data.hkc001;
	document.all.bxzq.value=response.data.bxzq;
	document.all.bxzqflag.value=response.data.bxzqflag;
	document.all.bxzq_S.value=bxzq_S;
	document.all.bxzq_E.value=bxzq_E;
	document.all.ake010S.value=ake010S.substr(0,4)+"-"+ake010S.substr(4,2)+"-"+ake010S.substr(6,2);
	document.all.ake010E.value=ake010E.substr(0,4)+"-"+ake010E.substr(4,2)+"-"+ake010E.substr(6,2);
	if(flag=='5'){
		odin.setSelectValue("jcbxbz",'0');
	}else if(flag=='4'||flag=='1'){
		if(ake010S==bxzq_S && ake010E==bxzq_E){
			odin.setSelectValue("jcbxbz",'0');
		}else{
			odin.setSelectValue("jcbxbz",'1');
		}
	}else{
		odin.setSelectValue("jcbxbz",'0');
	}

	document.all.aac003.value=response.data.aac003;
	document.all.aae135.value=response.data.aae135;
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.hkc200.value=response.data.hkc200;
	document.all.hkc301.value=response.data.hkc301;
	
	changeColor();
	var grids=Ext.getCmp("gridexp");
	if(flag=='5'){
		grids.getColumnModel().setHidden(10,false);
	}else{
		grids.getColumnModel().setHidden(10,true);
	}
}
function takeMedExpFail(response){
	odin.showErrorMessage("查询医保费用明细失败！"+response);
//	alert("查询医保费用明细失败！");
	return false;
}

function doAke010(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010S.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

function save(){
//	alert(document.all.aac001.value +'||'+ document.all.aac003.value+'||'+document.all.aae135.value);
//	return;
	expsum=document.all.expsum.value;
	cmflag=document.all.cmflag.value;
	flag=document.all.flag.value;
	var hkc052_ls=document.all.hkc052_ls.value;
	var hkc053=document.all.hkc053.value;
	var ake010S=document.all.ake010S.value.replace(/-/g,"");
	var ake010E=document.all.ake010E.value.replace(/-/g,"");
	var aae008=document.all.aae008.value;
	var aae010=document.all.aae010.value;
	var hkc200=document.all.hkc200.value;
	var hkc301=document.all.hkc301.value;
	var expcal=document.all.expcal.value;
	var xgyy=document.all.xgyy.value;
	document.all.hkc052.value= "审核意见:["+hkc052_ls + "],修改原因:[" + xgyy + "]";
//	alert(document.all.hkc052.value);
	if(cmflag=="1"&&(flag=="4"||flag=="1")){
		if(expsum<=0 && hkc053=="1"){
			odin.alert("所选报销费用为:"+expsum+"，没有达到报销标准！");
			return false;
		}
	}
	var cansave=false;
	var gridItemStore=Ext.getCmp("gridexp").store;
	for(var i=0; i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')==true){
			cansave=true;
			break;
		}
	}
	if(expsum==0 && hkc053=="1"){
		odin.alert("选择自负费用为0,请检查是否选择了有效费用！");
		return false;
	}
//	alert(cs);
    
	var hintMsg="";
	if(!hkc053||hkc053==null||hkc053==""){
		hintMsg=hintMsg+"审批结果不能为空;\n";
	}
	if(!hkc052_ls||hkc052_ls==null||hkc052_ls==""){
		hintMsg=hintMsg+"审批意见不能为空;\n";
	}
	if(aae008==null||aae008==""){
		hintMsg=hintMsg+"发放银行为空;\n";
	}
	if(aae010==null||aae010==""){
		hintMsg=hintMsg+"银行账号为空;\n";
	}
	if(hkc200==null||hkc200==""){
		hintMsg=hintMsg+"银行卡开户人姓名为空;\n";
	}
	if(hkc301==null||hkc301==""){
		hintMsg=hintMsg+"银行卡开户人姓名身份证为空;\n";
	}
//	alert(parseFloat(expcal));
//	alert(parseFloat(expsum));
	if(parseFloat(expcal)!=parseFloat(expsum)){
		if(xgyy==null||xgyy==""){
			hintMsg=hintMsg+"应报金额与实报金额不一致时修改原因不能为空;\n";
		}
	}
	//!confirm(hintMsg+"继续操作点 “确定”")
	if(hintMsg!=null&&hintMsg!=""){
      	alert(hintMsg+"请将以上信息补充完整!");
      	return false;
    }
	if(cansave){
		if(cs >0){
//			if(confirm("该数据正在保存，是否再次保存？")){
//				cs = cs +1;
//				odin.getGridJsonData("gridexp");
//				odin.submit(document.CivilMedClaimsAuditForm, saveSucc, null);	
//    		 }
    		 odin.alert("该数据正在保存或已保存，请勿重复保存！");
		}else{
			cs = cs +1;
			document.all.ake010S.value=ake010S;
			document.all.ake010E.value=ake010E;
			odin.getGridJsonData("gridexp");
			odin.submit(document.CivilMedClaimsAuditForm, saveSucc, saveFail);
		}
	}else{
		odin.alert("未选报销费用，不能保存！");
		return false;
	}
}

function saveSucc(response){
	alert("审批成功！");
	window.returnValue="ok";
	window.close();
}

function saveFail(response){
	odin.showErrorMessage(response);
	//odin.reset();
	return;
}

function doReset(){
	odin.reset();
}

function setDate(){
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var yyyye=date.getFullYear();
	var yyyys=date.getFullYear()-1;
	var ake010S=yyyys+"-"+mm+"-"+dd;
	var ake010E=yyyye+"-"+mm+"-"+dd;
	document.all.ake010S.value=ake010S;
	document.all.ake010E.value=ake010E;
}

function screeningSumRender(v,params){
//	alert(Ext.encode(v)+"=="+Ext.encode(params));
	var How=2;
	var Dight=v;
	Dight = Math.round(Dight * Math.pow(10, How)) / Math.pow(10, How);
	expsum=Dight;
	return Dight;
}

function checksum(row,col,data,gridname){
//	alert(Ext.encode(data));
	var expsum=0;
	var data=Ext.getCmp(gridname).store.data;
	var check=data.itemAt(row).get('check');
	var expcla=data.itemAt(row).get('expcla');
	var ekb065=data.itemAt(row).get('ekb065');
	var flag=document.all.flag.value;
	if(expcla=='1'){
		odin.alert("该费用已报销!");
		data.itemAt(row).set('check',false);
	}else{
		for(var i=0;i<data.length;i++){
			var bxbl=data.itemAt(i).get('bxbl');
			if(data.itemAt(i).get('check')==true){
				if(flag=='4'||flag=='1'){
					var jcbxbz=document.all.jcbxbz.value;
					if(jcbxbz==1){
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
					}else if(jcbxbz==0){
						expsum=accAdd(expsum,(data.itemAt(i).get('ekb065'))*expbxbl);
					}
				}else if(flag=='5'){
					if(bxbl){
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065')*bxbl);
					}
				}else{
					expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
				}
			}
		}
		if(flag=='4'||flag=='1'){
			if(expsum>bxqx){
				expsum=(expsum-bxqx)*expbxbl;
			}else{
				expsum = '0.0';
			}
		}
		document.all.expsum.value=expsum.toFixed(2);
		document.all.expcal.value=expsum.toFixed(2);
	}
	changeColor();
}

function checksumall(gridname,dateIndex){ 
	var expsum=0;
	var data=Ext.getCmp(gridname).store.data;
	var flag=document.all.flag.value;
	if(data.itemAt(0).get('check')==true){
		for(var i=0;i<data.length;i++){
			var bxbl=data.itemAt(i).get('bxbl');
			if(data.itemAt(i).get('expcla')=='1'){
//				alert(1);
				data.itemAt(i).set('check',false);
			}else{
				if(data.itemAt(i).get('check')==true){
					if(flag=='4'||flag=='1'){
						var jcbxbz=document.all.jcbxbz.value;
						if(jcbxbz==1){
							expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
						}else if(jcbxbz==0){
							expsum=accAdd(expsum,(data.itemAt(i).get('ekb065'))*expbxbl);
						}
					}else if(flag=='5'){
						if(bxbl){
							expsum=accAdd(expsum,data.itemAt(i).get('ekb065')*bxbl);
						}
					}else{
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
					}
				}
			}
		}
	}
	if(flag=='4'||flag=='1'){
		if(expsum>bxqx){
			expsum=(expsum-bxqx)*expbxbl;
		}else{
			expsum = '0.0';
		}
	}
	document.all.expsum.value=expsum.toFixed(2);
	document.all.expcal.value=expsum.toFixed(2);
	changeColor();
}

function accAdd(arg1,arg2){ 
	var r1,r2,m; 
	try{r1=arg1.toString().split(".")[1].length}catch(e){r1=0} 
	try{r2=arg2.toString().split(".")[1].length}catch(e){r2=0} 
	m=Math.pow(10,Math.max(r1,r2));
	return (arg1*m+arg2*m)/m;
//	return number(arg1.value)+number(arg2.value);
} 

function changeColor(){
	var gridColor = odin.ext.getCmp('gridexp');
	var view  = gridColor.getView();
	for(var j=0;j<gridColor.store.getCount();j++){
		var expcla = gridColor.store.getAt(j).get('expcla');
		if(expcla=="1"){
//			i++;
			view.addRowClass(j,'redbackgroundcolor');
		}else if(expcla=="2"){
			view.addRowClass(j,'yellowbackgroundcolor');
		}else if(expcla=="3"){
			view.addRowClass(j,'bluebackgroundcolor');
		}else{
			view.addRowClass(j,'whitebackgroundcolor');
		}
	}
}

function changeJcbxbz(){
	jcbxbz=document.all.jcbxbz.value;
//	alert(jcbxbz);
	if (jcbxbz=="0"){
		document.all.cmflag.value=0;
	}else{
		document.all.cmflag.value=1;
	}
//	alert(document.all.cmflag.value);
	tjbxje();
}


function tjbxje(){
	var expsum=0;
	var data=Ext.getCmp('gridexp').store.data;
	var flag=document.all.flag.value;
	for(var i=0;i<data.length;i++){
			var bxbl=data.itemAt(i).get('bxbl');
			if(data.itemAt(i).get('check')==true){
				if(flag=='4'||flag=='1'){
					var jcbxbz=document.all.jcbxbz.value;
					if(jcbxbz==1){
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
					}else if(jcbxbz==0){
						expsum=accAdd(expsum,(data.itemAt(i).get('ekb065'))*expbxbl);
					}
				}else if(flag=='5'){
					if(bxbl){
						expsum=accAdd(expsum,data.itemAt(i).get('ekb065')*bxbl);
					}
				}else{
					expsum=accAdd(expsum,data.itemAt(i).get('ekb065'));
				}
			}
		}
		if(flag=='4'||flag=='1'){
			if(expsum>bxqx){
				expsum=(expsum-bxqx)*expbxbl;
			}else{
				expsum = '0.0';
			}
		}
		document.all.expsum.value=expsum.toFixed(2);
		document.all.expcal.value=expsum.toFixed(2);
}

