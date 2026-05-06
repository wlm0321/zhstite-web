
var fileNameSim = "个人监控导出";
  var sheetNameSim ="个人监控导出";
    var querySQLSim = "";
     


function doTime(obj){
  var thisTime = obj.value.replace(/-/g,"");
  if(thisTime==""){
    obj.value="";
  }else{
    obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
  }  
}
function doAae031(obj){
  doTime(obj);
  if(obj.value==""){
    return false;
  }
  if(obj.value<document.all.ake010bg.value){
    alert("开始时间不能大于结束时间！");
    obj.value="";
  }
}

function doTab(obj){
  if(window.event.keyCode == "0x09"){
    doTime(obj);
  }
}

function getInfo(record,index){
  document.all.aaz107.value=record.get('key');
  document.all.akb020.value=record.get('value'); 
}
function query1(){
       
  var querySQL="";                                                                                                                                                                                    
  var querySQL1="";    
  var querySQL2="";  
  var ake010bg="";
  var ake010ed="";                                                                                                                                                                                
  querySQL1="select  y.eac001,y.aac003,aae135,y.eae020,y.aae044,y.ake010,y.AAE030,y.aae031,y.AKB067,y.sbzf,y.AKE029,y.aaz216,y.aac001 from (select distinct(c.aaz216) aaz216 from kc22 c ,kc25 b,kb01 k ,v_catalog v where b.aaz216=c.aaz216 and b.aae283=b.aae283 and v.ake001=c.ake001 and k.aaz107=b.aaz107 and b.aka077='0' and c.aka063='300' and c.EKE093<>'0' ";
if(document.all.ake010bg.value){
  querySQL2="and b.ake010>="+document.all.ake010bg.value.replace(/(-)/g,"")+" \n";
  ake010bg="and a.ake010>="+document.all.ake010bg.value.replace(/(-)/g,"")+" \n";
}
if(document.all.ake010ed.value){
  querySQL2=querySQL2+"and b.ake010<="+document.all.ake010ed.value.replace(/(-)/g,"")+" \n";
  ake010ed="and a.ake010<="+document.all.ake010ed.value.replace(/(-)/g,"")+" \n";
}
 if(document.all.aaz107.value){
   querySQL2=querySQL2+"and k.aaz107='"+document.all.aaz107.value+"' \n";
 }
if(document.all.akb023.value){
   querySQL2=querySQL2+"and k.akb023='"+document.all.akb023.value+"' \n";
 }
 if(document.all.zxml.value){
   querySQL2=querySQL2+"and v.ake002='"+document.all.zxml.value+"' \n";
 }
 if(document.all.ake005.value){
   querySQL2=querySQL2+"and c.ake005='"+document.all.ake005.value+"' \n";
 }
 if(document.all.ake001.value){
   querySQL2=querySQL2+"and c.ake001='"+document.all.ake001.value+"' \n";
 }
 if(document.all.ake006.value){
   querySQL2=querySQL2+"and c.ake006='"+document.all.ake006.value+"' \n";
 }
  if(document.all.aae019.value){
   querySQL2=querySQL2+"and c.aae019>='"+document.all.aae019.value+"' \n";
 }
//  if(document.all.eke056.value){
//   querySQL2=querySQL2+"and c.eke056<='"+document.all.eke056.value+"' \n";
// }
   if(document.all.aka068.value){
   querySQL2=querySQL2+"and c.aka068>='"+document.all.aka068.value+"' \n";
 }
 if(document.all.aka101.value){
   querySQL2=querySQL2+"and k.aka101='"+document.all.aka101.value+"' \n";
 }
  
 if(document.all.akc226.value){
   querySQL2=querySQL2+"and c.akc226>='"+document.all.akc226.value+"' \n";
 }
  if(document.all.djsl.value){
   querySQL2=querySQL2+"and c.akc226*c.AKA068>='"+document.all.djsl.value+"' \n";
 }
 if(document.all.aka030.value){
   querySQL2=querySQL2+"and b.aka030='"+document.all.aka030.value+"' \n";
 }
  var sql9="";
    var ywlx=document.all.ywlx.value;
    if(ywlx!=null&&ywlx!=""){
                
               if(ywlx=='1'){
                 sql9=" '11','12','13','14' ,'16','17','18','19'  ";
               }
                if(ywlx=='2'){
                  sql9=" '21','22','23','24' ,'25'  ,'27','28','29'  ";
                }
                   if(ywlx=='3'){
                  sql9=" 15  ";//门诊规定病
                  
                }
                    if(ywlx=='4'){
                  sql9=" 26 "; //家庭病床
                }
                
                
                
      querySQL2=querySQL2+" and b.aka130 in( " +sql9+") ";  
    }
   if(document.all.eae0201.value.replace(/(-)/g,"").length>0){
    //  alert(document.all.eae0201.value);
    if(document.all.eae0201.value=='22'){
     
        querySQL2=querySQL2+" and b.eae020 in('20','24') and b.akc021<>'31' ";
    }else if(document.all.eae0201.value=='33'){
       querySQL2=querySQL2+" and b.eae020 in('20','24')   ";
    }  
    else if(document.all.eae0201.value!='31'){
     querySQL2=querySQL2+" and b.eae020='"+document.all.eae0201.value+"'";
  }else{
   querySQL2=querySQL2+" and b.akc021 =31 ";  
  }
  }
    if(document.all.zcyje.value){
       querySQL2=querySQL2+"group by c.aaz216, EKE093  having count(1)>1 ";
        if(document.all.eke056.value){
   querySQL2=querySQL2+" and count(c.eke056)<='"+document.all.eke056.value+"' \n";
 }
 querySQL2=querySQL2+"and  sum(AAE019)>'"+document.all.zcyje.value+"') x,(select b.eac001,b.aac003,b.aae135,k.aae044,a.ake010,a.AAE030,a.aae031,a.AKB067,a.ELC007-a.AKE029 sbzf ,a.AKE029,a.aaz216,a.eae020,a.aac001 from kc25 a,ac01 b,kb01 k  where a.aac001=b.aac001 and a.aaz107=k.aaz107 and a.aka077='0' "+ ake010bg + ake010ed+" ) y where x.aaz216=y.aaz216"; }   
else{  
  querySQL2=querySQL2+"group by c.aaz216, EKE093  having count(1)>1 ";
    if(document.all.eke056.value){
   querySQL2=querySQL2+" and count(c.eke056)<='"+document.all.eke056.value+"' \n";
 }
 querySQL2=querySQL2+"  ) x,(select b.eac001,b.aac003,b.aae135,k.aae044,a.ake010,a.AAE030,a.aae031,a.AKB067,a.ELC007-a.AKE029 sbzf ,a.AKE029,a.aaz216,a.eae020,a.aac001 from kc25 a,ac01 b,kb01 k  where a.aac001=b.aac001 and a.aaz107=k.aaz107 and a.aka077='0' "+ ake010bg + ake010ed+" ) y where x.aaz216=y.aaz216";  
 
  }       
        querySQL1 =querySQL1 + querySQL2+" order by y.aac001"; 
   
//            document.all.zcyje.value=   querySQL1;          
     odin.loadPageGridWithQueryParams("grihd1",{querySQL:querySQL1,sqlType:"SQL"});                                                                                                                    
                   
                   
    
}

function getOpsenoInfo(grid, rowIndex, colIndex, event){
    var aac001 = grid.store.getAt(rowIndex).get('aac001');
  var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medexpquery/OpenmedexpqueryAction.do?aac001="+aac001,null,"help:no;status:yes;dialogWidth:50;dialogHeight:40");  
  }
                                                                                                                                                                                                      
      function expMyExcelML(){                                                                                                                                                                       
                                                                                                                                                                                                      
    odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");                                                                                                          
    }     
    
    function openQuery(){
  var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");  
  if(rs){
    document.all.aaz107.value=rs.aaz107;
    odin.setSelectValue("aae044",rs.aae044);
  }  
}


