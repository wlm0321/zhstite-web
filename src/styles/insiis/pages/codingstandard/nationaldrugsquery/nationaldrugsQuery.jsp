<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>国家药品查询</title>
<odin:head />
</head>

<body>
<odin:base>

	<odin:MDParam></odin:MDParam>
	<script type="text/javascript" src="nationaldrugsQuery.js"></script>

	<table width="98%">
		<tr>
			<td><odin:groupBox title="查询条件">
				<table border="0" id="myform" align="center" width="100%"
					cellpadding="0" cellspacing="0">
					<tr>
						<odin:textEdit property="gam001" label="药品代码" size="20" />
						<odin:textEdit property="gam002" label="注册名称" size="20" />
						<td align="right" colspan="1"><odin:button
							text="查询(<U>Q</U>)" handler="query" /></td>
					</tr>
				</table>
			</odin:groupBox></td>
		</tr>
	</table>

	<odin:gridWithPagingTool property="grid1" autoFill="false"
		title="医保医用耗材信息" topToolBar="myToolBar1"
		url="/common/pageQueryAction.do?method=query" pageSize="500"
		width="768" height="540" isFirstLoadData="true" forceNoScroll="false">
					<odin:gridJsonDataModel>
				 <odin:gridDataCol name="check" />
				 <odin:gridDataCol name="gam022" />
                 <odin:gridDataCol name="gam001" />
                 <odin:gridDataCol name="gam002" />
                 <odin:gridDataCol name="gam003" />
                 <odin:gridDataCol name="gam004" />
                 <odin:gridDataCol name="gam005" />
                 <odin:gridDataCol name="gam006" />
                 <odin:gridDataCol name="gam007" />
                 <odin:gridDataCol name="gam008" />
                 <odin:gridDataCol name="gam009" />
                 <odin:gridDataCol name="gam010" />
                 <odin:gridDataCol name="gam011" />
                 <odin:gridDataCol name="gam012" />
                 <odin:gridDataCol name="gam013" />
                 <odin:gridDataCol name="gam014" />
                 <odin:gridDataCol name="gam015" />
                 <odin:gridDataCol name="gam016" />
                 <odin:gridDataCol name="gam017" />
                 <odin:gridDataCol name="gam018" />
                 <odin:gridDataCol name="gam019" />
                 <odin:gridDataCol name="gam020" />
                 <odin:gridDataCol name="gam021" isLast="ture"/>
                </odin:gridJsonDataModel>
	            <odin:gridColumnModel>
                  <odin:gridRowNumColumn />
                  <odin:gridColumn header="selectall" dataIndex="check" editor="checkbox" width="30" edited="false" hidden="true" />
                  <odin:gridColumn header="数据来源" dataIndex="gam022" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品代码" dataIndex="gam001" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册名称" dataIndex="gam002" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="商品名称" dataIndex="gam003" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册剂型" dataIndex="gam004" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="实际剂型" dataIndex="gam005" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="注册规格" dataIndex="gam006" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="实际规格" dataIndex="gam007" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="包装材质" dataIndex="gam008" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小包装数量" dataIndex="gam009" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小制剂单位" dataIndex="gam010" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="最小包装单位" dataIndex="gam011" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品企业" dataIndex="gam012" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="批准文号" dataIndex="gam013" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="药品本位码" dataIndex="gam014" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="市场状态" dataIndex="gam015" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="分包装企业" dataIndex="gam016" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="医保药品名称" dataIndex="gam017" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="2020版甲乙类" dataIndex="gam018" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="医保剂型" dataIndex="gam019" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="编号" dataIndex="gam020" width="80" editor="text" edited="false" />
                  <odin:gridColumn header="备注" dataIndex="gam021" width="80" editor="text" edited="false" isLast="ture" />
           </odin:gridColumnModel>
  <odin:gridJsonData>
         {data:[]}
  </odin:gridJsonData>
	</odin:gridWithPagingTool>

</odin:base>

</body>
</html>

<tags:SysParam />

