<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>1</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="getAae140KeyAndValueStub.js"></script>
<script type="text/javascript" src="getPersonFundCollectInfoByManualInsertTwoStub.js"></script>
<body>
<odin:groupBox title="征收信息">
	<table border="0" id="myform1"  width="100%"  cellpadding="0" cellspacing="0">
		<tr>
		    <td colspan="6">
		    <table>
		    <tr>
				<tags:BasicCorpInfoSimple selectSuccess="getOrgInf" selectFailure="orgSearch" dispWidth="240"/>
			</tr>
			</table>
			</td>	
		</tr>
	</table>
	<table border="0" id="myform1"  width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
			<odin:select property="aae140" label="险种" codeType="AAE140" editor="false" width="110" onchange="getRulesType()"/> 
			<odin:textEdit  label="统筹区编码" property="aaa027" />
       		
       </tr>
       <tr>
       		<odin:select property="eac003" label="缴费月数" data="['1','月数为1'],['0','月数为0']" value="1" />
       		<td colspan="2">
				<table>
					<tr>
						<odin:dateEdit property="aae003beg" label="应缴年月" format="Ym" width="75" maxlength="6" />
							<td nowrap>-</td>
						<odin:dateEdit property="aae003end"format="Ym" width="75" maxlength="6" />
						
					</tr>
				</table>
			</td>
       		
       </tr>
       <tr>
			<odin:textEdit property="aic020" label="月缴费基数" width="110"/>
			
			<odin:select property="aaz289" label="征缴费率" codeType="AAZ289" editor="false"></odin:select>
			<odin:select property="ezd001" label="特殊标志" editor="false" codeType="EZD001" editor="false" value="00" width="110"/>
       </tr>
       <tr>
			<odin:select property="aab033" label="征收方式" editor="false" codeType="AAB033" value="0" width="110"/>
			<odin:select property="eac002" label="应征类型" value="0" codeType="EAC002" />
			<odin:select property="aaa115" label="应缴类型" codeType="AAA115" value="1" width="110"/> 
       </tr>
	   <tr>
	     	<odin:select property="aae078" label="到帐标志" editor="true" codeType="AAE078" editor="false" width="110" value="1" onchange="changeAae079()"/>
		 	<odin:dateEdit property="aae079" label="到账日期" maxlength="8" onchange="changeAae079Format(this)" /> 
		 	<td>
		 		<odin:checkbox property="choose" label="到账日期取应缴年月"  onclick="chooseAae079()"/>
		 	</td>
	   </tr>
    </table>
	<table border="0" id="myform2"  width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	     <odin:textEdit property="a1" label="单位缴费比例/100" width="60" value="0"/>
	     <odin:textEdit property="a2" label="个人缴费比例/100" width="60" value="0"/>
	     <odin:textEdit property="a3" label="单位划账比例/100" width="60" value="0"/>
	     <odin:textEdit property="a4" label="个人划账比例/100" width="60" value="0"/>
	   </tr>	
	   <tr>
	     <odin:textEdit property="eaa010" label="单位缴费金额" width="60" value="0"/>
	     <odin:textEdit property="eaa007" label="个人缴费金额" width="60" value="0"/>
	     <odin:textEdit property="eaa043" label="单位划账金额" width="60" value="0"/>
	     <odin:textEdit property="eaa042" label="个人划账金额" width="60" value="0"/>
	   </tr>		   	      	          	   	   	      	          	   
	</table>
</odin:groupBox> 
<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
     <tr>
       <td width="30%"></td>
       <td>
          <odin:button text="生成"  handler="create"/>
       </td>
       <td>
          <odin:button text="确定"  handler="save"/>
       </td>
       <td>
          <odin:button text="取消"  handler="remove"/>
       </td>      
       <td>
          <odin:button text="关闭"  handler="windowClose"/>
       </td>
       <td width="30%"></td>
     </tr>  
</table>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:editgrid  property="grid3" topBarId="myToolBar" title="人员应征明细"  counting="true" 
grouping="true" groupCol="year"  autoFill="false"  width="714" height="260" >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="check"/>	
	    <odin:gridDataCol name="year"/>	
	    <odin:gridDataCol name="flag"/>	
	    <odin:gridDataCol name="aaa027"/>	
	    <odin:gridDataCol name="aaz157"/>	
	    <odin:gridDataCol name="aaz159"/>	
	    <odin:gridDataCol name="eac066"/>	
	    <odin:gridDataCol name="aac013"/>	
	    <odin:gridDataCol name="aaz223"/>
	    <odin:gridDataCol name="eaz058"/>
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	    <odin:gridDataCol name="aab001"/>
	    <odin:gridDataCol name="aab004"/>
	    <odin:gridDataCol name="aaz001"/>
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>	
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="aae026"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae028"/>
	  	<odin:gridDataCol name="aae029"/>
	  	<odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="eac002"/>
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="选择" dataIndex="check" editor="checkbox" width="40" edited="false"/>
    	<odin:gridColumn  header="年度" dataIndex="year" width="60" hidden="true"/>
    	<odin:gridColumn  header="修改标志" dataIndex="flag" edited="false" hidden="true"/>
    	<odin:gridColumn  header="统筹区编码" dataIndex="aaa027" edited="true" width="60"/>
    	<odin:gridColumn  header="人员保险明细ID" dataIndex="aaz157" edited="false" hidden="true"/>
    	<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159" edited="false" hidden="true"/>
    	<odin:gridColumn  header="人员应征明细ID" dataIndex="aaz223" edited="false" hidden="true"/>
    	<odin:gridColumn  header="缴费结算单ID" dataIndex="eaz058" edited="false" hidden="true"/>
    	<odin:gridColumn  header="参保身份" dataIndex="eac066" editor="select" codeType="EAC066" edited="false" hidden="true"/>
    	<odin:gridColumn  header="用工形式" dataIndex="aac013" editor="select" codeType="AAC013" edited="false" hidden="true"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="70"/>
		<odin:gridColumn  header="特殊标志" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false" width="70"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="60" editor="text" edited="true"/>
		<odin:gridColumn  header="业务期" dataIndex="aae002" edited="false" editor="text" edited="true" width="90"/>
		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="60" editor="text" hidden="true" edited="false" />
		<odin:gridColumn  header="单位名称" dataIndex="aab004" width="120" editor="text" edited="false"/>
		<odin:gridColumn  header="组织ID" dataIndex="aaz001" edited="false" hidden="true"/>
        <odin:gridColumn  header="人员缴费基数" dataIndex="aic020"  width="100" editor="number" edited="true"/>
        <odin:gridColumn  header="缴费月数" dataIndex="eac003"  width="60" editor="number" edited="true"/>
        <odin:gridColumn  header="总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" editor="number" edited="true"/>
	  	<odin:gridColumn  header="单位应缴金额" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="90" editor="number" edited="true"/>
	  	<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="90" editor="number" edited="true"/>
	  	<odin:gridColumn  header="单位应缴划账金额" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="120" editor="number" edited="true"/> 	
	  	<odin:gridColumn  header="个人应缴划账金额" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" editor="number" edited="true"/>
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" editor="number" edited="true"/>
	  	<odin:gridColumn  header="财政应拨款划账金额" dataIndex="aae025" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" editor="number" edited="true"/>
	  	<odin:gridColumn  header="个帐应缴统筹金额" dataIndex="aae026" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" editor="number" edited="true"/>
	  	<odin:gridColumn  header="个帐应缴统筹划账金额" dataIndex="aae027" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" editor="number" edited="true"/>
	  	<odin:gridColumn  header="其他来源应缴金额" dataIndex="aae028" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" editor="number" edited="true"/>
	  	<odin:gridColumn  header="其他来源应缴划账金额" dataIndex="aae029" countType="sum" summaryRenderer="odin.defaultSumRender" width="110" editor="number" edited="true"/>
	  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="80" codeType="AAA115" editor="select" edited="true"/>
	  	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="120" codeType="EAC002" editor="select" edited="true"/>
	  	<odin:gridColumn  header="征缴规则参数" dataIndex="aaz289" width="120" codeType="AAZ289" editor="select"  edited="true"/>
	  	<odin:gridColumn  header="征收方式" dataIndex="aab033" width="120" codeType="AAB033" editor="select" edited="true"/>
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="AAE078" edited="true"/>
	  	<odin:gridColumn  header="到账日期" dataIndex="aae079" width="150" editor="text" edited="true" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
</body>
<script type="text/javascript">
   var aac001;
   Ext.onReady(function(){
   		var date=SysParam.opym.toString();
   		document.all.aae079.value=date.substr(0,4)+"-"+date.substr(4,2)+"-01"; 
       aac001=window.parent.aac001_p.value;
       if(aac001==null||aac001==""){
          alert("请先输入人员社保编码");
          parent.odin.ext.getCmp('insert').hide();
          return false;
       }       
       //getAae140KeyAndValue(aac001,getAae140KeyAndValueSuccess,null);
   });
   function getAae140KeyAndValueSuccess(response){
       odin.reSetSelectData('aae140',response.data);	
	   var aae140=document.all.aae140.value;  
	   if (odin.cueSelectArrayData.length > 0) {
			eval("window." + aae140 + "_select = odin.cueSelectArrayData; ");
	   }
       if(eval("window."+aae140+"_select")){
            sel_data  = eval(aae140+"_select");
            for(i=0;i<sel_data.length;i++){
                if(sel_data[i][1] == value){
                    grid.store.getAt(row).set(aae140,sel_data[i][0]);
                }
            }
       }
   }
   function windowClose(){
       parent.odin.ext.getCmp('insert').hide();
   }
   
   function create(){
        var aaa027=document.all.aaa027.value;
		var aic020=document.all.aic020.value;
		var aae140=document.all.aae140.value;
		var aae003beg=document.all.aae003beg.value;
		var aae003end=document.all.aae003end.value;
		var aaz001=document.all.aaz001.value;
		var aae079=document.all.aae079.value;
		var aaz289=document.all.aaz289.value;
		var eac003=document.all.eac003.value;
		
		if(aaz001==''||aaz001==null){
			alert("请选择单位");
			return false;
		}
		if(aae140==null||aae140==''){
			alert("请选择险种");
			return false;
		}
		if(aic020==''||aic020==null){
			alert("请输入月缴费基数");
			return false;
		}
		if(aae003beg==''||aae003beg==null){
			alert("请输入应缴开始年月");
			return false;
		}
		if(aae003end==''||aae003end==null){
			alert("请输入应缴结束年月");
			return false;
		}
		if(eac003==''||eac003==null){
			alert("请输入缴费月数");
			return false;
		}
		if(aaz289==''||aaz289==null)
			aaz289=0;
		var collectInfo={};
		collectInfo.aac001=aac001;
		collectInfo.aaz001=aaz001;
		collectInfo.aaa027=aaa027;
		collectInfo.aae140=aae140;
		collectInfo.aic020=aic020;
		collectInfo.aab033=document.all.aab033.value;
		collectInfo.aae041=aae003beg;
		collectInfo.aae042=aae003end;
		collectInfo.eac002=document.all.eac002.value;
		collectInfo.aae078=document.all.aae078.value;
		collectInfo.aaa115=document.all.aaa115.value;
		collectInfo.a1=document.all.a1.value;
		collectInfo.a2=document.all.a2.value;
		collectInfo.a3=document.all.a3.value;
		collectInfo.a4=document.all.a4.value;
		collectInfo.eaa010=document.all.eaa010.value;
		collectInfo.eaa007=document.all.eaa007.value;
		collectInfo.eaa043=document.all.eaa043.value;
		collectInfo.eaa042=document.all.eaa042.value;
		collectInfo.ezd001=document.all.ezd001.value;
		collectInfo.aaz289=aaz289;
		collectInfo.eac003=eac003;
	   	if(aae079!=''&&aae079!=null)
		aae079=aae079.replace(/\s|\-/g, "");//去掉所有空格及"-"
	   collectInfo.aae079=aae079;
       getPersonFundCollectInfoByManualInsertTwo(collectInfo,getPersonFundCollectInfoByManualInsertTwoSuccess,null,true,true);
	   //windowClose();
   }

   ///////////////////////获取需要增加的应征明细//////////////////////////
   var rs=new Array();
   var l=0;
   function getPersonFundCollectInfoByManualInsertTwoSuccess(response){
        //rs=response;
        var aab001=document.all.aab001.value;
        var aab004=document.all.aab004.value;
        var aaz001=document.all.aaz001.value;
        //alert(aab001+"-"+aab004);
  		var collectStore=Ext.getCmp("grid3").store;
  		var collectData=new Array();
  		//var ezd001=document.all.ezd001.value;
  		//var aae079=document.all.aae079.value;
  		var k=0;
  		var str='';
  		for(var i=0;i<response.data.length;i++){
	  		if(response.data[i].flag == true){
	  			collectData[k]=new Ext.data.Record({});
	  			rs[l]=new Ext.data.Record({});
	  			collectData[k].data.check=true;
	            rs[l].data.check=true;
	            collectData[k].data.year=response.data[i].year;
	            rs[l].data.year=response.data[i].year;
	            collectData[k].data.flag="insert";	
	            rs[l].data.flag="insert";	
	            collectData[k].data.aab001=aab001;
	            rs[l].data.aab001=aab001;
	            collectData[k].data.aab004=aab004;
	            rs[l].data.aab004=aab004;
	            collectData[k].data.aaz001=aaz001;
	            rs[l].data.aaz001=aaz001;
	            collectData[k].data.aaz157=response.data[i].aaz157;
	            rs[l].data.aaz157=response.data[i].aaz157;
	            collectData[k].data.aaa027=response.data[i].aaa027;
	            rs[l].data.aaa027=response.data[i].aaa027;
	            collectData[k].data.aaz159=response.data[i].aaz159;
	            rs[l].data.aaz159=response.data[i].aaz159;
	            collectData[k].data.eac066=response.data[i].eac066;
	            rs[l].data.eac066=response.data[i].eac066;
	            collectData[k].data.aac013=response.data[i].aac013;
	            rs[l].data.aac013=response.data[i].aac013;
	            collectData[k].data.aaz223=response.data[i].aaz223;
	            rs[l].data.aaz223=response.data[i].aaz223;
	            //collectData[k].data.eaz058=response.data[i].eaz058;
	            //rs[l].data.eaz058=response.data[i].eaz058;
	            collectData[k].data.aae140=response.data[i].aae140;	
	            rs[l].data.aae140=response.data[i].aae140;
	            collectData[k].data.aae002=response.data[i].aae002;
	            rs[l].data.aae002=response.data[i].aae002;
	            collectData[k].data.aae003=response.data[i].aae003;
	            rs[l].data.aae003=response.data[i].aae003;
	            collectData[k].data.aic020=response.data[i].aic020;
	            rs[l].data.aic020=response.data[i].aic020;
	            collectData[k].data.eac003=response.data[i].eac003;	
	            rs[l].data.eac003=response.data[i].eac003;
	            collectData[k].data.aae058=response.data[i].aae058;
	            rs[l].data.aae058=response.data[i].aae058;	  
	            collectData[k].data.aae020=response.data[i].aae020;
	            rs[l].data.aae020=response.data[i].aae020;	
	            collectData[k].data.aae022=response.data[i].aae022;
	            rs[l].data.aae022=response.data[i].aae022;
	            collectData[k].data.aae021=response.data[i].aae021;	
	            rs[l].data.aae021=response.data[i].aae021; 	
	            collectData[k].data.aae023=response.data[i].aae023;	
	            rs[l].data.aae023=response.data[i].aae023;        
	            collectData[k].data.aae024=response.data[i].aae024;	
	            rs[l].data.aae024=response.data[i].aae024;
	            collectData[k].data.aae025=response.data[i].aae025;	
	            rs[l].data.aae025=response.data[i].aae025;
	            collectData[k].data.aae026=response.data[i].aae026;	
	            rs[l].data.aae026=response.data[i].aae026;
	            collectData[k].data.aae027=response.data[i].aae027;	
	            rs[l].data.aae027=response.data[i].aae027;
	            collectData[k].data.aae028=response.data[i].aae028;	
	            rs[l].data.aae028=response.data[i].aae028;
	            collectData[k].data.aae029=response.data[i].aae029;	
	            rs[l].data.aae029=response.data[i].aae029; 
	            collectData[k].data.aae078=response.data[i].aae078;	
	            rs[l].data.aae078=response.data[i].aae078;
	            collectData[k].data.aaa115=response.data[i].aaa115;
	            rs[l].data.aaa115=response.data[i].aaa115;
	            //var aae079=response.data[i].aae079;
	            //alert(aae079);
	            //var date=SysParam.sysdate;
	            var aae079=response.data[i].aae079;
	            //alert(aae079);
	            if(aae079!=null&&aae079!='')
	            {
	            	aae079=odin.Ajax.formatDateTime(aae079);
		            aae079=aae079.replace(/\s|\-/g, "");//去掉所有空格及"-"
		            collectData[k].data.aae079=aae079.substr(0,8);
		            rs[l].data.aae079=aae079.substr(0,8);
	            }
	            else
	            {
	            	collectData[k].data.aae079='';
	            	rs[l].data.aae079='';
	            }
	            //alert(time);
	            //collectData[k].data.aae079=time;
	            collectData[k].data.aaz223=response.data[i].aaz223;
	            rs[l].data.aaz223=response.data[i].aaz223;
	            collectData[k].data.eac002=response.data[i].eac002;
	            rs[l].data.eac002=response.data[i].eac002;
	            collectData[k].data.aab033=response.data[i].aab033;
	            rs[l].data.aab033=response.data[i].aab033;
	            collectData[k].data.aaz289=response.data[i].aaz289;
	            rs[l].data.aaz289=response.data[i].aaz289;
	            collectData[k].data.ezd001=response.data[i].ezd001;
	            rs[l].data.ezd001=response.data[i].ezd001;
	            l++;
	            k++;
	  		} 
	  		else
	  			str+=response.data[i].aae002+'，';
  		}
  		//collectStore.removeAll();
  		collectStore.add(collectData);
  		if(str!='')
  			alert(str+"已有缴费记录");	    
   }
   
   //function changeAaz289(){
       //var aae140=document.all.aae140.value;
       //odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null);
   //}
   
   function save(){
      window.parent.getPersonFundCollectInfoByManualInsertSucc(rs);
      windowClose();     
   }
   
   function remove(){
      var collectStore=Ext.getCmp("grid3").store;
      collectStore.removeAll();
      rs=new Array();
      l=0;
   }
   
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	    if(rs!=null&&rs!='')
	   		getOrgInf(rs);
	   	else
	   	{
	   		alert("单位不存在，请重选输入");
	   		return false;
	   	}
	}
	
	function getOrgInf(response){
	}
	function changeAae079()
	{
		var aae078=document.all.aae078.value;
		var aae079=document.all.aae079.value;
		if(aae078=='0'){
			document.all.aae079.value='';
			odin.ext.getCmp('aae079').disable();
		}
		else
			if(aae079==''){
		   		var date=SysParam.sysdate;
		   		document.all.aae079.value=date.format('Y-m-d'); 
				odin.ext.getCmp('aae079').enable();
			}
	}
	function chooseAae079()
	{
		var choose=document.all.choose.checked;
		var aae079=document.all.aae079.value;
		if(choose==true){
			document.all.aae079.value='';
			odin.ext.getCmp('aae079').disable();
		}
		else
			if(aae079==''){
		   		var date=SysParam.sysdate;
		   		document.all.aae079.value=date.format('Y-m-d'); 
				odin.ext.getCmp('aae079').enable();
			}
	}
	function changeAae079Format(obj)
	{
		var aae079=obj.value;
		aae079 = aae079.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae079!=""&&aae079!=null){
			 if(aae079.length<6){
	          alert("到账年月位数不对，手动输时正确的格式为『19841001』或『1984-10-01』！");
	          document.all.aae079.value="";
			  document.all.aae079.focus();
	          return false;
			 }
		}
		doChangeDate(obj);
	}
	
    //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		obj.value = date.format('Y-m-d');
    }
     ///////////根据险种过滤征缴规则参数
 function getRulesType()
 {
 	var aae140 = document.all.aae140.value;
 	odin.setSelectValue("aaz289",null);
   	odin.loadDataForSelectStore('aaz289','AAZ289',aae140,null,true);
 }
</script>
</html>
<tags:SysParam />


