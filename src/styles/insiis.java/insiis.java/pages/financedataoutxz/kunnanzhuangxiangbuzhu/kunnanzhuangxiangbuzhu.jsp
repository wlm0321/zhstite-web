<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>财务应付明细</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>


</head>
<script type="text/javascript" src="kunnanzhuangxiangbuzhu.js"></script>
<body>

<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnRemove"/>
	<odin:buttonForToolBar isLast="true"  text="导出(<U>S</U>)" handler="expPersonInfo"  iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>

<br>
<br>

<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
	<tr> 
		<odin:dateEdit property="aae002" required="true" label="业务年月" format="Ym"/>   
	</tr>
</table>
</odin:groupBox> 
 		<odin:editgrid  property="gird2"   title="查询结果数据" width="800"  height="320" pageSize="100" bbarId="PageToolBar"  url="/common/pageQueryAction.do?method=query" >
			<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaa027"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="money" type="float"/>
				<odin:gridDataCol name="bzrs"/>
				<odin:gridDataCol name="hjssq"/>	
				<odin:gridDataCol name="hjssjd"/>
				<odin:gridDataCol name="sm"  isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="gird2"  width="10" dataIndex="check" edited="true" editor="checkbox"/>
				<odin:gridColumn header="统筹区编码"  width="30" dataIndex="aaa027" />
				<odin:gridColumn header="姓名" width="50" dataIndex="aac003"  />
				<odin:gridColumn header="身份证" width="50" dataIndex="aae135"  />
				<odin:gridColumn header="补助金额" width="40" dataIndex="money" />
				<odin:gridColumn header="补助人数" width="40" dataIndex="bzrs" />
				<odin:gridColumn header="户籍所属区" width="30" dataIndex="hjssq"/>
				<odin:gridColumn header="户籍所属街道" width="50" dataIndex="hjssjd"/>
				<odin:gridColumn header="说明" width="30" dataIndex="sm"  isLast="true"  />
			</odin:gridColumnModel>
			
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>	
		
</odin:base>

</body>
</html>

