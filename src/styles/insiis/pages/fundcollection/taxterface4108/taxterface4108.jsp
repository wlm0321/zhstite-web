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
<script type="text/javascript" src="taxterface4108.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script type="text/javascript" src="getDYStub.js"></script>
<odin:form action="/com/insigma/siis/local/module/fundcollection/taxterfacle4108/SaveAction.do?method=save" method="post">

 <tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="审核不通过" handler="saveFail" iconCls="iconToolBarBtnSave" />
	<odin:buttonForToolBar isLast="true" text="审核通过" handler="onSave" iconCls="iconToolBarBtnSave" />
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
		            <odin:select property="aab301_"  label="行政区划" codeType="AAB301"  filter=" AAA102 IN ('330411','330402','330400') " />
		         </td>
		      </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
<table width="100%" >     
<tr>
	<td>
		<odin:groupBox title="备注"> 
		   <table>
		      <tr>
		         <td>
		            <odin:textEdit property="aac013"  label="社保审核意见"  />
		         </td>
		      </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
<odin:hidden property="falg" />
<odin:hidden property="jslx" />
<odin:hidden property="aab001" />
<odin:hidden property="aab004" />

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:editgrid property="grid" title="任务调度信息" width="784" height="400" topBarId="myToolBar1" bbarId="pagetoolbar" pageSize="100" autoFill="false" url="/common/pageQueryAction.do?method=query" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aab301"/>
  <odin:gridDataCol name="id"/>
  <odin:gridDataCol name="sbbm"/>
  <odin:gridDataCol name="aaz001"/>
  <odin:gridDataCol name="aab001"/>
  <odin:gridDataCol name="aab004"/>
  <odin:gridDataCol name="aae140"/>
  <odin:gridDataCol name="fkssqq"/>
  <odin:gridDataCol name="fkssqz"/>
  <odin:gridDataCol name="rkjs"/>
  <odin:gridDataCol name="ytjs"/>
  <odin:gridDataCol name="tfyy"/>
  <odin:gridDataCol name="sqtfly"/>
  <odin:gridDataCol name="khyhhh"/>
  <odin:gridDataCol name="khyh"/>
  <odin:gridDataCol name="yhzh"/>
  <odin:gridDataCol name="yhkhm"/>
  <odin:gridDataCol name="lxr"/>
  <odin:gridDataCol name="lxdh" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="选择"  dataIndex="check"   editor="checkbox" width="40" edited="true"  />
  <odin:gridColumn  header="统筹区" width="60" dataIndex="aab301"  editor="select"   edited="false"/>
  <odin:gridColumn  header="ID号" width="60" dataIndex="id"  editor="text"   edited="false" hidden="true"/>
  <odin:gridColumn  header="税号"  width="80" dataIndex="sbbm" editor="text"  edited="false" />
  <odin:gridColumn  header="单位内码" width="60" dataIndex="aaz001"  editor="text"   edited="false" hidden="true"/>
  <odin:gridColumn  header="单位编码" width="60" dataIndex="aab001"  editor="text"   edited="false" hidden="true"/>
  <odin:gridColumn  header="单位名称"  width="100" dataIndex="aab004" editor="text"  edited="false"  />
  <odin:gridColumn  header="险种"  width="80" dataIndex="aae140" editor="select"  edited="false" />
  <odin:gridColumn  header="款费所属期起"  width="80" dataIndex="fkssqq" editor="text"  edited="false"  />
  <odin:gridColumn  header="款费所属期止"  width="80" dataIndex="fkssqz" editor="text"  edited="false"  />
  <odin:gridColumn  header="入库金额"  width="80" dataIndex="rkjs" editor="text"  edited="false"  />
  <odin:gridColumn  header="应退金额"  width="80" dataIndex="ytjs" editor="text"  edited="false"  />
  <odin:gridColumn  header="退费原因"  width="80" dataIndex="tfyy" editor="text"  edited="false" />
  <odin:gridColumn  header="申请退费原因"  width="80" dataIndex="sqtfly" editor="text"  edited="false"  />
  <odin:gridColumn  header="开户银行行号"  width="80" dataIndex="khyhhh" editor="text"  edited="false" />
  <odin:gridColumn  header="开户银行"  width="80" dataIndex="khyh" editor="text"  edited="false"  />
  <odin:gridColumn  header="银行账号"  width="80" dataIndex="yhzh" editor="text"  edited="false" />
  <odin:gridColumn  header="银行开户名"  width="80" dataIndex="yhkhm" editor="text"  edited="false"  />
  <odin:gridColumn  header="联系人"  width="80" dataIndex="lxr" editor="text"  edited="false"  />
  <odin:gridColumn  header="联系电话"  width="80" dataIndex="lxdh" editor="text"  edited="false" isLast="true"/>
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
</odin:form>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

