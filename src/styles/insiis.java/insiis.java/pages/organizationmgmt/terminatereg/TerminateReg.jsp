<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="TerminateReg.js"></script>
<script type="text/javascript" src="findOrgInfoStub.js"></script>
<script type="text/javascript" src="getAb02InfoStub.js"></script>
<script type="text/javascript" src="checkOrgInsTypeStub.js"></script>
<script type="text/javascript" src="checkOrgFundStub.js"></script>
<script type="text/javascript" src="checkOrgPersonTypeStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/organizationmgmt/terminatereg/SaveAction.do?method=save" method="post">
 <table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
  </table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table width="100%">
  <tr>
     <td>
       <odin:groupBox title="单位信息">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple selectSuccess="getOrgInfo" dispWidth="550" selectFailure="orgSearch" />
				</tr>
		    </table>
		</odin:groupBox>
		<odin:groupBox title="单位基本信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:textEdit property="aab030" label="税号" readonly="true"/>
				 <odin:textEdit property="aae006" label="单位地址" colspan="4" size="78" readonly="true" />
			   </tr>
			   <tr>
                 <odin:select property="aab019" label="单位类型"   codeType="AAB019"  readonly="true"/>				
                 <odin:select property="aab020" label="经济类型"  codeType="AAB020" readonly="true"/>
				 <odin:textEdit property="aab003" label="组织机构代码" readonly="true"/> 
			   </tr>
			   <tr>
			     <odin:select property="aab023" label="主管部门" codeType="AAB023" readonly="true"/> 
				 <odin:select property="aab021" label="隶属关系" codeType="AAB021"  readonly="true"/> 
				 <odin:select property="aab022" label="所属行业"  codeType="AAB022" readonly="true"/>
			   </tr>
			</table>
		</odin:groupBox>
	    <odin:groupBox title="单位终止信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:dateEdit property="aae035" label="&nbsp;&nbsp;&nbsp;注销年月" format="Y-m"
			     				required="true" onchange="checkAae035(this)" maxlength="10" />  
				 <odin:textEdit property="eab016" label="注销原因" colspan="4" maxlength="100" required="true" size="80" />
			   </tr>			   		   
			</table>
		</odin:groupBox>
     </td>
  </tr>
</table>
<div id="grid1">
<odin:gridSelectColJs name="aae140" codeType="aae140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="aab033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab051" codeType="AAB051" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:editgrid property="ab02" applyTo="grid1" title="险种信息" width="784" height="250">
         <odin:gridDataModel>
				<odin:gridDataCol name="aaz308" />
				<odin:gridDataCol name="aaz040" />
				<odin:gridDataCol name="aaa027" />
				<odin:gridDataCol name="eaz132" />
				<odin:gridDataCol name="aaz001" />
				<odin:gridDataCol name="aae140" />
				<odin:gridDataCol name="aab033" />
				<odin:gridDataCol name="aab050" />
				<odin:gridDataCol name="aae030" />
				<odin:gridDataCol name="aab051" />
				<odin:gridDataCol name="aaz289" />
				<odin:gridDataCol name="ezd001" />
				<odin:gridDataCol name="eaa018" />
				<odin:gridDataCol name="aae035" />
				<odin:gridDataCol name="aae160" />
				<odin:gridDataCol name="eac086" isLast="true" />
          </odin:gridDataModel>
          <odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="事件ID" width="50" dataIndex="aaz308" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="单位参保情况ID" width="50" dataIndex="aaz040" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="统筹区编码" width="50" dataIndex="aaa027" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="类型" width="20" dataIndex="eaz132" codeType="EAZ132" editor="text" edited="false" hidden="true"/>
				<odin:gridColumn header="组织ID" width="30" dataIndex="aaz001" editor="text" edited="false" hidden="true"/>
	            <odin:gridColumn  header="险种类型" width="100" dataIndex="aae140" codeType="AAE140" editor="select"  edited="false"/>
	            <odin:gridColumn  header="征收方式" width="100" dataIndex="aab033" codeType="AAB033" editor="select"  edited="false"/>
	            <odin:gridColumn header="参保日期" width="100" dataIndex="aab050" editor="date" edited="false"  hidden="true"/>
	            <odin:gridColumn header="开始年月" width="100" dataIndex="aae030" editor="data" edited="false" />
	            <odin:gridColumn  header="参保状态" width="150" dataIndex="aab051" codeType="AAB051" editor="select"  edited="false" />
	            <odin:gridColumn header="征缴参数规则类别" width="120" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false" />
				<odin:gridColumn header="特殊标志" width="100" dataIndex="ezd001" codeType="EZD001" editor="select" edited="false" />
	            <odin:gridColumn header="默认选中" width="100" dataIndex="eaa018" codeType="EAA018" editor="checkbox" edited="false" hidden="true"/>
	            <odin:gridColumn header="变更日期" width="100" dataIndex="aae035" edited="false" hidden="true"/>
	            <odin:gridColumn header="变更原因" width="100" dataIndex="aae160" edited="false" hidden="true"/>
	            <odin:gridColumn header="是否建账" width="100" dataIndex="eac086" codeType="EAC086" editor="checkbox" edited="false" isLast="true" hidden="true"/>
          </odin:gridColumnModel>	
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		

</odin:editgrid>
</div>
<odin:hidden property="personTeminateFalg" value="false"/>
<odin:hidden property="jfjzrq"/>
</odin:form>
</odin:base>
</body>
<script>
	Ext.onReady(function(){
       var aae035=SysParam.opym.toString();
       document.all.aae035.value=aae035.substr(0,4)+"-"+aae035.substr(4,2);
       /*
       aae035=""+SysParam.opym;
       var mm=aae035.substr(4,2);
       var yy=aae035.substr(0,4);
       if(mm=='01'){
       	  yy=yy-1;
       	  mm="12";
       }else{
       	  mm=mm-1;
       	  if(mm<10){
       	  	mm="0"+mm;
       	  }	  
       } 
       var date=Date.parseDate(''+yy+''+mm,'Ym'); 
       date.setMonth(date.getMonth()+1);   
       date.setDate(0);
       var time=yy+""+mm+""+date.getDate();
       document.all.jfjzrq.value=time;
       */
	});
</script>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

