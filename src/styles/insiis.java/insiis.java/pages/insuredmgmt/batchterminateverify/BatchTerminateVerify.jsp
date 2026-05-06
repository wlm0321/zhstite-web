<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<table width="100%" >     
	<tr>
		<td>
			<div id="div_grid1"></div>
	    </td>
		<td margin="0" valign="top" align="left" width="100%">
			<table align="left" cellpadding="0" cellspacing="0" width="100%">
			    <tr>
			        <td margin="0" valign="top"  width="100%">
						<odin:groupBox title="单位信息">
							<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
							   <odin:tabLayOut />
							   <tr>
							     <odin:textIconEdit property="a1" label="单位编号" disabled="true" size="10"/> 
							     <odin:textEdit property="a2" label="" size="82" disabled="true" colspan="4"/> 
							   </tr>			    		   			    		   
							</table>
						</odin:groupBox>
			        </td>
			    </tr>     
				<tr>
					<td>
						<odin:groupBox title="变动信息">
							<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
							   <odin:tabLayOut />
							   <tr>
							     <odin:select property="a3" data="['0508', '辞退、辞职'],['0509', '其他原因中断缴费'],['0601', '在职人员死亡']" size="10" disabled="true" label="减少原因"/> 
							     <odin:dateEdit property="a5" size="10" label="减少年月" disabled="true"/>
							     <td width="150"></td>
							   </tr>			    		   
							</table>
						</odin:groupBox>		                  			
					</td>	
				</tr>
				<tr>
				    <td>
				        <div id="div_grid2"></div>
				    </td>
				</tr>
				<tr>
				    <td>
						<table border="0" id="myform3" align="" width="100%"  cellpadding="0" cellspacing="0">
						   <tr>
						    <td width="460"></td>
						    <td width="60" ><odin:button text="操作日志" handler ="doSave" /></td>
						    <td width="60" align="center"><odin:button text="&nbsp审核&nbsp" handler ="doSave" /></td>
						    <td width="60" align="center"><odin:button text="&nbsp关闭&nbsp" handler ="doSave" /></td>
						   </tr>
						</table>	    
				    </td>
				</tr>				
			</table>		
	    </td>
	</tr>

</table> 
  
<odin:gridWithCheckBox property="grid1" title="人员信息" applyTo="div_grid1" width="160" height="536">
			<odin:gridDataModel>
			  <odin:gridDataCol name="eac012" />
			  <odin:gridDataCol name="aac003" isLast="true" />
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridSmColumn />
			  <odin:gridColumn  header="社保编码" width="80" dataIndex="eac012" />
			  <odin:gridColumn  header="姓名" width="80" dataIndex="aac003" isLast="true"/>
			</odin:gridColumnModel>
			<odin:griddata>
			        ['001','张三'],
			        ['002','李四'],
			        ['003','王五'],
			        ['004','张三丰'],
			        ['005','乔丰'],
			        ['006','段玉'],
			        ['007','虚竹'],
			        ['008','西门吹雪'],
			        ['009','小李飞刀']
			</odin:griddata>		
</odin:gridWithCheckBox>
<odin:grid property="grid2" title="减少人员列表" applyTo="div_grid2" width="603" height="160">
<odin:gridDataModel>
  <odin:gridDataCol name="first" />
  <odin:gridDataCol name="second" />   
  <odin:gridDataCol name="third"/>
  <odin:gridDataCol name="fourth"/>
  <odin:gridDataCol name="fifth" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  id="yes" header="社保编号"  dataIndex="first" />
  <odin:gridColumn  header="身份证号" dataIndex="second" width="70"/>
  <odin:gridColumn  header="姓名" width="30" dataIndex="third" />
  <odin:gridColumn  header="减少原因" width="65" dataIndex="fourth" />
  <odin:gridColumn  header="减少年月" dataIndex="fifth" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['0000101','331023198410266637','聂风','其他原因中断缴费','200712']
</odin:griddata>		
</odin:grid>
</odin:base>
</body>
</html>

