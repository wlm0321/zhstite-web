<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>离休二乙补拨复审</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/hrenteraccountverify/SaveAction.do?method=save" method="post">
<script type="text/javascript" src="queryInfoStub.js"></script>
<script type="text/javascript" src="HrEnterAccountVerify.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script> 
	
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="审核通过" handler="save"/>
	<odin:buttonForToolBar isLast="true"  text="审核不通过" handler="update"/>
</odin:toolBar>

<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<table width="98%" >

<tr>
  <td>
     <odin:groupBox title="输入查询条件">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <tags:BasicPeopleInfoSimple />
			     <odin:textEdit property="aac003" label="姓名"  size="20"></odin:textEdit>
			     <odin:textEdit property="aae135" label="身份证号码" size="22"></odin:textEdit>
			   </tr>
			   <tr>
			   	 <odin:select property="aae016" label="复核状态" required="true" codeType="AAE016" width="145"/>
			   	 <odin:hidden property="flag"/>
                 <td colspan="3">
					<table>
						<tr>
							<odin:dateEdit property="ake010_str" label="经办时间段" size="10" onchange="startDate(this)" />
							<td nowrap>—</td>
							<odin:dateEdit property="ake010_end" size="10" onchange="endDate(this)" />
						</tr>		
					</table>
				</td>	     		
                 <td align="left"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
               </tr>		   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

<odin:gridSelectColJs name="akc021" codeType="AKC021"/>
<odin:editgrid property="grid1" autoFill="false" title="补拨申请信息" width="768" height="300">
	<odin:gridJsonDataModel>
		  <odin:gridDataCol name="check"/>
		  <odin:gridDataCol name="ekz031" />  
		  <odin:gridDataCol name="eac001" />
		  <odin:gridDataCol name="aac003" />
		  <odin:gridDataCol name="akc021" />
		  <odin:gridDataCol name="eke083" />
		  <odin:gridDataCol name="aae011" />
		  <odin:gridDataCol name="aae036" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		  <odin:gridColumn header="选择" width="50" dataIndex="check" gridName="grid1" header="selectall" editor="checkbox" edited="true"/>
		  <odin:gridColumn  header="结算流水号" dataIndex="ekz031" width="100"/>
		  <odin:gridColumn  header="社保编号"  dataIndex="eac001" width="100"/>
		  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
		  <odin:gridColumn  header="医疗人员类别" codeType="AKC021" editor="select" edited="false" dataIndex="akc021" width="100"/>
		  <odin:gridColumn  header="划入金额"  dataIndex="eke083" width="80"/>
		  <odin:gridColumn  header="经办人"  dataIndex="aae011" width="100"/>
		  <odin:gridColumn  header="经办时间"  dataIndex="aae036" width="100" isLast="true"/>
	  </odin:gridColumnModel>
	<odin:gridJsonData>
	        {
			    data:[]
			}	
	</odin:gridJsonData>		
</odin:editgrid>
</odin:form>
<script>
	Ext.onReady(function(){	
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;		
		 document.all.ake010_str.value=sysdate;
		 document.all.ake010_end.value=sysdate;
		 odin.setSelectValue("aae016","0");	
	});
</script>
</odin:base>
</body>
</html>

