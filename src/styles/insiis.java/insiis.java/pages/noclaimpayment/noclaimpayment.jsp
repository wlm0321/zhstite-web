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
</head>
<body>
<odin:base>
<script type="text/javascript" src="noclaimpayment.js"></script>

<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="查询信息"> 
		   <table>
		      <tr>
		         <td>
		            <odin:dateEdit property="aae152" label="申报日期" format="Ymd"></odin:dateEdit>
		            <odin:select property="aab301"  label="统筹区" codeType="AAB301"  filter=" aaa105 ='330400' " />
		         </td>
		      </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
 </table>
  <odin:gridSelectColJs name="aae145" codeType="AAE145B" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae149" codeType="AAE149B" ></odin:gridSelectColJs>

<odin:editgrid property="tasktable" title="不见面报销信息" width="784" height="400" topBarId="myToolBar1" bbarId="pagetoolbar" pageSize="200" autoFill="false" url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaz308"/>
  <odin:gridDataCol name="aae099"/>
  <odin:gridDataCol name="aaa027"/>
  <odin:gridDataCol name="aae135"/>   
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="eac101" />
  <odin:gridDataCol name="aae135a" />
  <odin:gridDataCol name="aac003a" />
  <odin:gridDataCol name="eac101a" />
  <odin:gridDataCol name="aae145" />
  <odin:gridDataCol name="aae146" />
  <odin:gridDataCol name="aae147" />
  <odin:gridDataCol name="aae148" />
  <odin:gridDataCol name="aae149" />
  <odin:gridDataCol name="aae150" />
  <odin:gridDataCol name="aae151" />
  <odin:gridDataCol name="aae152" /> 
  <odin:gridDataCol name="aae153" isLast="true"/>  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="不见面报销接口ID" width="120" dataIndex="aaz308"  editor="text"   edited="false" hidden="true" />
  <odin:gridColumn  header="申报渠道"  width="60" dataIndex="aae099" editor="text"  edited="false"  hidden="true" />
  
  <odin:gridColumn  header="填报人身份证号码" width="120" dataIndex="aae135"   editor="text"  edited="false" />
  <odin:gridColumn  header="姓名" width="100" dataIndex="aac003"  editor="text"  edited="false" />
  <odin:gridColumn  header="手机号码" width="120" dataIndex="eac101"  editor="text"  edited="false" />
  <odin:gridColumn  header="报销人身份证号码" width="120" dataIndex="aae135a"  editor="text"  edited="false" />
  <odin:gridColumn  header="姓名" width="100" dataIndex="aac003a"  editor="text"   edited="false" />
  <odin:gridColumn  header="手机号码" width="120" dataIndex="eac101a"  editor="text"  edited="false" />
  <odin:gridColumn  header="快递公司" width="120" dataIndex="aae145" edited="false" editor="select" codeType="AAE145B" />
  
 
  <odin:gridColumn  header="快递单号" width="60" dataIndex="aae146"  editor="text"  edited="false" />
  <odin:gridColumn  header="发票张数" width="140" dataIndex="aae147"  editor="text"  edited="false" />
  <odin:gridColumn  header="费用总额" width="150" dataIndex="aae148"  editor="text"  edited="false" />
  <odin:gridColumn  header="开户银行" width="120" dataIndex="aae149" hidden="false"  editor="select" codeType="AAE149B"  edited="false" />
  <odin:gridColumn  header="银行卡卡号" width="120" dataIndex="aae150"  editor="text"   edited="false" />
  <odin:gridColumn  header="银行卡户名" width="100" dataIndex="aae151" hidden="false"  editor="text"   edited="false" />
  <odin:gridColumn  header="申请日期" width="80" dataIndex="aae152"  editor="text"  edited="false" />  
  <odin:gridColumn  header="办理进度" width="60" dataIndex="aae153" edited="false" editor="text" hidden="true" isLast="true"  />	
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>

<script>
	Ext.onReady(function(){
	   
	    query();
	    
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

