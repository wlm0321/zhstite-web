<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>超龄老人单独工伤到龄自动暂停缴费及查询</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="laorenautostop.js"></script>
<script defer="defer" language="javascript"> 

</script>

</head>
<body>

<odin:base>  
	<div id="btnToolBarDiv" style="height: 0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />		
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:fill />
		<odin:buttonForToolBar text="查询" handler="getIc02"/>	
		<odin:fill />	
		<odin:buttonForToolBar text="保存" handler="save"/>
		<odin:fill />
		<odin:buttonForToolBar text="清屏" handler="clear" isLast="true"/>
	</odin:toolBar>
	
	<odin:form action="/com/insigma/siis/local/module/insuredmgmt/laorenautostop/SaveAction.do?method=save" method="post">
	<odin:groupBox title="查询条件">
	          <table border="0"  align="center" width="100%"  cellpadding="0" cellspacing="0">			   		   
	                <tr>
	                <odin:select property="eac066" label="参保身份" codeType="EAC066" filter=" aaa102 in('160','170')" editor="false"  /> 
		           	<odin:textEdit property="aac001" label="人员编码" />
		            <odin:textEdit property="aaz001"  label="组织ID" />
		            </tr>
	                <tr>
	                <odin:dateEdit property="aac031" label="变更年月"  format="Ym" />
	              	<odin:select property="aac004" label="性别" codeType="AAC004" editor="false"/>	               
	                </tr>	        			                
					<odin:hidden property="saveData"/>
	          </table>
          </odin:groupBox>
	
	
	</odin:form>
	
	<!--<odin:gridSelectColJs name="aaa119" codeType="AAE140"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eac040" codeType="EAC040"></odin:gridSelectColJs>
	--><odin:editgrid  property="grid1" title="人员列表" height="450" width="900" pageSize="500"
			autoFill="false" url="/common/pageQueryAction.do?method=query" topBarId="myToolBar1">
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aab001" />
			<odin:gridDataCol name="aaz157" />
			<odin:gridDataCol name="aaz159" />
			<odin:gridDataCol name="aab004" />
			<odin:gridDataCol name="eac001" />
			<odin:gridDataCol name="aae135" />
			<odin:gridDataCol name="aac003" />
			<odin:gridDataCol name="aac004" />
			<odin:gridDataCol name="aac006" />
			<odin:gridDataCol name="aac031" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true"/>	
			<odin:gridColumn header="人员保险明细ID" width="0" dataIndex="aaz157"  hidden="true" />
			<odin:gridColumn header="人员参保关系ID" width="0" dataIndex="aaz159"  hidden="true" />
			<odin:gridColumn header="单位编号" width="100" dataIndex="aab001"  edited="false" />
			<odin:gridColumn header="单位名称" width="100" dataIndex="aab004"  edited="false" />
			<odin:gridColumn header="社保号" width="100" dataIndex="eac001"  edited="false" />
			<odin:gridColumn header="身份证号" width="100" dataIndex="aae135"  edited="false" />			
			<odin:gridColumn header="姓名" width="80" dataIndex="aac003"  edited="false" />
			<odin:gridColumn header="性别"  width="50" dataIndex="aac004"  editor="select" codeType="AAC004" edited="false"/>	
			<odin:gridColumn header="出生年月" width="80" dataIndex="aac006" edited="false"  />		
			<odin:gridColumn header="参保情况" width="80" dataIndex="aac031"  isLast="true" editor="select" codeType="AAC031" edited="false"/>		
		</odin:gridColumnModel>
<odin:gridJsonData>
	{
       'totalCount':0,
		'data':[]
    }
</odin:gridJsonData>

</odin:editgrid>
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
</odin:base>
</body>
</html>



