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
						<odin:groupBox title="人员基础信息">	
							<table border="0" cellpadding="0" cellspacing="0" align="center" width="100%" >
								<tr>
									<odin:textIconEdit property="eac012" label="社保编码" disabled="true" size="10"></odin:textIconEdit>
									<odin:textEdit property="aac002" label="身份证号码" disabled="true" size="10"></odin:textEdit>
									<odin:textEdit property="aac003" label="姓名" disabled="true" size="10"></odin:textEdit>
								</tr>
								<tr>
									<odin:dateEdit property="aac006" label="出生日期" disabled="true" size="10"></odin:dateEdit>
									<odin:select property="ekc002" label="医保类型" disabled="true" data="['01','在职公务员'],['02','退休公务员'],['03','在职企业'],['04','退休企业'],['05','离休'],['06','二乙']" size="10"></odin:select>
								</tr>
							</table>
						</odin:groupBox>
			        </td>
			    </tr> 
				<tr>
					<td>
						<odin:groupBox title="变动信息">
							<table border="0" id="myform1" align="left" width="80%"  cellpadding="0" cellspacing="0">
							   <odin:tabLayOut />
							   <tr>
							     <odin:textIconEdit property="a1_" label="单位编号" size="13" disabled="true"/>  
								 <odin:textEdit property="a2_" label="单位名称" size="40"    disabled="true" colspan="4" />
							   </tr>
							   <tr>
							     <odin:select property="a1" label="变动类型" size="13" data="['00', '险种修改'],['01', '险种增加'],['02', '险种减少']" width="144" disabled="true"/>
							     <odin:textEdit property="a3" label="备注" size="40"   colspan="4" disabled="true"/>  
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
			  <!--odin:gridDataCol name="checkflag" />   -->  
			  <odin:gridDataCol name="eac012" />
			  <odin:gridDataCol name="aac003" isLast="true" />
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridSmColumn />
			  <!--  odin:gridColumn  id="yes" header="审核" width="20" dataIndex="checkflag" />-->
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

<odin:gridWithCheckBox property="grid2" applyTo="div_grid2" title="参保险种信息" width="603" height="300">
<odin:gridDataModel>
  <odin:gridDataCol name="first" />
  <odin:gridDataCol name="second" />   
  <odin:gridDataCol name="third"/>
  <odin:gridDataCol name="fourth"/>
  <odin:gridDataCol name="fifth" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  id="yes" header="险种"  dataIndex="first" />
  <odin:gridColumn  header="本次参保时间" dataIndex="second" />
  <odin:gridColumn  header="缴费基数"  dataIndex="third" />
  <odin:gridColumn  header="参保单位" dataIndex="fourth" />
  <odin:gridColumn  header="缴费比例" dataIndex="fifth" isLast="true"/>
</odin:gridColumnModel>
<odin:griddata>
        ['养老金','2007-01-17','80','浙江工程有限公司','8%']
</odin:griddata>		
</odin:gridWithCheckBox>

</odin:base>
</body>
</html>

