
function doPrint1(waterMarkName, //水印内容，必须要
          reportName,//报表名称，即放软报表的cpt的文件名
          aac147,//身份证
          report_no,//单据号
          aac003,//姓名
          aac004,//性别
          aae006,//地址
          aaf013,//镇
          aaf030,//社区
          aac067,//电话
          bab110,//征地时间
          bac032,//县市区
          aaz289,//征地档次
          payyear,//每年缴费金额
          yearnum,//补缴年限
          paylow,//小写金额
          payup  //大写金额
          ){
  waterMarkName = encodeURI(encodeURI(waterMarkName));
  var url = "http://192.168.12.119:17091/httpService/printReport.pdf?reportName="+reportName+"&waterMarkName="+waterMarkName+"&printMap=";
  var printMap = encodeURI(encodeURI("\"AAC147\":\""+aac147+"\"," +
      "\"REPORT_NO\":\""+report_no+"\"," +
      "\"AAC003\":\""+aac003+"\"," +
      "\"AAC004\":\""+aac004+"\"," +
      "\"AAE006\":\""+aae006+"\"," +
      "\"AAF013\":\""+aaf013+"\"," +
      "\"AAF030\":\""+aaf030+"\"," +
      "\"AAC067\":\""+aac067+"\"," +
      "\"BAB110\":\""+bab110+"\"," +
      "\"bac032\":\""+bac032+"\"," +
      "\"AAZ289\":\""+aaz289+"\"," +
      "\"YEARPAY\":\""+payyear+"\"," +
      "\"YEARNUM\":\""+yearnum+"\"," +
      "\"PAYLOW\":\""+paylow+"\"," +
      "\"PAYUP\":\""+payup+"\""));
  url += printMap;
  window.open(url);
}

function doPrint(){
//  var username = encodeURI(encodeURI("\"AAC147\":\"123\",\"REPORT_NO\":\"321\",\"AAC003\":\"测试\",\"AAC004\":\"男\",\"AAE006\":\"嘉兴市\",\"AAF013\":\"嘉兴镇\",\"AAF030\":\"嘉兴社区\",\"AAC067\":\"12345678\",\"BAB110\":\"20200101\",\"AAZ289\":\"100档\",\"PAYYEAR\":\"100\",\"YEARNUM\":\"10\",\"PAYLOW\":\"987\",\"PAYUP\":\"玖佰捌拾柒\""));
//  var url = "http://127.0.0.1:17090/httpService/printReport.pdf?reportName=VilPerLandRequisitionFineCpt&printMap="+username;
//  window.open(url);
  
  doPrint1('顾金贵',
      'report6',
      '33041119380110301X',//身份证
      '330400202012160001',//单据号
      '顾金贵',//姓名
      '男',//性别
      '嘉兴市南湖区',//地址
      '城南街道',//镇
      '渔业村',//社区
      '13090200101',//电话
      '2020年08月05日',//征地时间
      '南湖区',//县市区
      'A',//征地档次
      '7200',//每年缴费金额
      '460',//补缴年限
      '200000',//小写金额
      '贰拾万'//大写金额
      );
}





function doPrint1_1(waterMarkName, //水印内容，必须要
	    reportName,//报表名称，即放软报表的cpt的文件名
	          aac147,//身份证
	          report_no,//单据号
	          aac003,//姓名
	          aac004,//性别
	          aae006,//地址
	          aaf013,//镇
	          aaf030,//社区
	          aac067,//电话
	          bab110,//征地时间
	          bac032,//县市区
	          aaz289,//征地档次
	          payyear,//每年缴费金额
	          yearnum,//补缴年限
	          paylow,//小写金额
	          payup,//大写金额
	          eae007a,//领取生活补贴起始时间
	          eae007b,// 领取居保待遇起始时间
	          aae010kh,//社保卡号
	          aae008,//开户银行
	          aae010,//银行账号
	          aae013 //备注 
	          ){
	  waterMarkName = encodeURI(encodeURI(waterMarkName));
	  var url = "http://192.168.12.119:17091/httpService/printReport.pdf?reportName="+reportName+"&waterMarkName="+waterMarkName+"&printMap=";
	  var printMap = encodeURI(encodeURI("\"AAC147\":\""+aac147+"\"," +
	      "\"REPORT_NO\":\""+report_no+"\"," +
	      "\"AAC003\":\""+aac003+"\"," +
	      "\"AAC004\":\""+aac004+"\"," +
	      "\"AAE006\":\""+aae006+"\"," +
	      "\"AAF013\":\""+aaf013+"\"," +
	      "\"AAF030\":\""+aaf030+"\"," +
	      "\"AAC067\":\""+aac067+"\"," +
	      "\"BAB110\":\""+bab110+"\"," +
	      "\"bac032\":\""+bac032+"\"," +
	      "\"AAZ289\":\""+aaz289+"\"," +
	      "\"YEARPAY\":\""+payyear+"\"," +
	      "\"YEARNUM\":\""+yearnum+"\"," +
	      "\"PAYLOW\":\""+paylow+"\"," +
	      "\"EAE007A\":\""+eae007a+"\"," +
	      "\"EAE007B\":\""+eae007b+"\"," +
	      "\"AAE010kh\":\""+aae010kh+"\"," +
	      "\"AAE008\":\""+aae008+"\"," +
	      "\"AAE010\":\""+aae010+"\"," +
	      "\"AAE013\":\""+aae013+"\"," +
	      "\"PAYUP\":\""+payup+"\""));
	  url += printMap;
	  window.open(url);
	}

	function doPrint_1(){
	//  var username = encodeURI(encodeURI("\"AAC147\":\"123\",\"REPORT_NO\":\"321\",\"AAC003\":\"测试\",\"AAC004\":\"男\",\"AAE006\":\"嘉兴市\",\"AAF013\":\"嘉兴镇\",\"AAF030\":\"嘉兴社区\",\"AAC067\":\"12345678\",\"BAB110\":\"20200101\",\"AAZ289\":\"100档\",\"PAYYEAR\":\"100\",\"YEARNUM\":\"10\",\"PAYLOW\":\"987\",\"PAYUP\":\"玖佰捌拾柒\""));
	//  var url = "http://127.0.0.1:17090/httpService/printReport.pdf?reportName=VilPerLandRequisitionFineCpt&printMap="+username;
	//  window.open(url);
	  
	  doPrint1_1('顾金贵',
	      'report7',
	      '33041119380110301X',//身份证
	      '330400202012160001',//单据号
	      '顾金贵',//姓名
	      '男',//性别
	      '嘉兴市南湖区',//地址
	      '城南街道',//镇
	      '渔业村',//社区
	      '13090200101',//电话
	      '2020年08月05日',//征地时间
	      '南湖区',//县市区
	      'A',//征地档次
	      '7200',//每年缴费金额
	      '460',//补缴年限
	      '200000',//小写金额
	      '贰拾万',//大写金额
	      '2020年01月',//
	      '2020年12月',//
	      '1204068101001307527',//
	      '工商银行',//
	      '1204068101001307527',//
	      '被征地'//
	      
	      
	      
	      
	      
	      
	      );
	}



